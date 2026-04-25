package com.chaken.es;

import java.lang.reflect.Field;
import java.util.Objects;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.chaken.constant.BaseConstants;
import com.chaken.exception.CommonException;
import com.chaken.utils.ESHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.index.IndexResponse;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.action.update.UpdateRequest;
import org.elasticsearch.action.update.UpdateResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.rest.RestStatus;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.xcontent.XContentType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


/**
 * @author he.chen@hand-china.com
 */
@Component
public class ElasticsearchOperator {

    private static final Logger LOGGER = LoggerFactory.getLogger(ElasticsearchOperator.class);

    private final RestHighLevelClient esClient;
    private final ObjectMapper objectMapper;

    public ElasticsearchOperator(RestHighLevelClient esClient, ObjectMapper objectMapper) {
        this.esClient = esClient;
        this.objectMapper = objectMapper;
    }

    public <T> T selectByPrimaryKey(String indexName, String idFieldKey, Long idFieldValue, Class<T> clazz) {
        SearchRequest searchRequest = new SearchRequest(indexName);
        SearchSourceBuilder sourceBuilder = new SearchSourceBuilder();

        sourceBuilder.query(QueryBuilders.termQuery(idFieldKey, idFieldValue));
        sourceBuilder.size(1);
        searchRequest.source(sourceBuilder);
        SearchResponse searchResponse;

        try {
            searchResponse = esClient.search(searchRequest, RequestOptions.DEFAULT);
            if (searchResponse == null) {
                return null;
            }
            SearchHit[] searchHits = searchResponse.getHits().getHits();
            if (searchHits.length == 0) {
                return null;
            }
            return objectMapper.readValue(searchHits[0].getSourceAsString(), clazz);
        } catch (Exception e) {
            throw new CommonException("selectByPrimaryKey exception", e);
        }
    }

    public <T> int insertSelective(String indexName, T entity, String idFieldName) {
        try {
            Long idFieldValue = ESHelper.createId();
            setFieldValue(entity, idFieldName, idFieldValue);

            IndexRequest indexRequest = new IndexRequest(indexName);
            indexRequest.id(String.valueOf(idFieldValue));
            indexRequest.source(buildJsonIndexSource(entity), XContentType.JSON);
            IndexResponse response = esClient.index(indexRequest, RequestOptions.DEFAULT);
            LOGGER.debug("insert success:{}", response.status());
            if (Objects.equals(response.status(), RestStatus.CREATED)) {
                return BaseConstants.Digital.ONE;
            } else if (Objects.equals(response.status(), RestStatus.OK)) {
                // 该id已存在,数据被更新的情况
                return BaseConstants.Digital.ZERO;
            } else {
                throw new CommonException(String.format("insert failed, result:%s entity:%s", response.getResult(), entity));
            }
        } catch (Exception e) {
            throw new CommonException(String.format("insert entity:%s exception", entity), e);
        }
    }

    public <T> int updateByPrimaryKey(String indexName, T entity, String idFieldName) {
        try {
            Object idFieldValue = getFieldValue(entity, idFieldName);

            UpdateRequest updateRequest = new UpdateRequest();
            updateRequest.id(idFieldValue.toString());
            updateRequest.index(indexName);
            updateRequest.doc(buildJsonIndexSource(entity), XContentType.JSON);

            UpdateResponse response = esClient.update(updateRequest, RequestOptions.DEFAULT);
            LOGGER.debug("update success:{}", response.status());
            if (Objects.equals(response.status(), RestStatus.OK)) {
                return BaseConstants.Digital.ONE;
            }
            return BaseConstants.Digital.ZERO;
        } catch (Exception e) {
            throw new CommonException(String.format("updateByPrimaryKey exception, entity:%s", entity), e);
        }
    }

    public static Object getFieldValue(Object entity, String fieldName) {
        try {
            Class<?> clazz = entity.getClass();
            Field field = clazz.getDeclaredField(fieldName);
            field.setAccessible(true);
            return field.get(entity);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to get field: " + fieldName, e);
        }
    }

    public static void setFieldValue(Object entity, String fieldName, Object value) {
        try {
            Class<?> clazz = entity.getClass();
            Field field = clazz.getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(entity, value);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to set field: " + fieldName, e);
        }
    }

    private <T> String buildJsonIndexSource(T entity) {
        return JSON.toJSONString(entity, BaseConstants.Pattern.DATETIME, JSONWriter.Feature.WriteMapNullValue);
    }
}
