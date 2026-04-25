package com.chaken.controller;


import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Resource;

import com.chaken.entity.OrchInstance;
import com.chaken.es.ElasticsearchOperator;
import com.chaken.es.mapper.OrchInstanceEsMapper;
import com.chaken.utils.EasyEsHelper;
import com.chaken.utils.MethodHandleUtil;
import org.dromara.easyes.common.params.SFunction;
import org.dromara.easyes.core.conditions.update.LambdaEsUpdateWrapper;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.collapse.CollapseBuilder;
import org.elasticsearch.search.sort.SortOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

/**
 * @author he.chen@hand-china.com  2023/7/12 17:04
 */
@RestController
public class EsController {

    @Autowired
    private ElasticsearchOperator elasticsearchOperator;
    @Resource
    private OrchInstanceEsMapper orchInstanceEsMapper;

    @GetMapping("/insert")
    public Object insert(@RequestBody OrchInstance orchInstance) {
        return orchInstanceEsMapper.insert(orchInstance);
       //  return orchInstanceEsMapper.updateById(orchInstance);
    }

    @GetMapping("/update")
    public Object update(@RequestBody OrchInstance orchInstance) throws InvocationTargetException, IllegalAccessException {
        //return EsUpdateWrapperUtils.updateFieldsById(orchInstanceEsMapper, orchInstance, "batchNum", "instanceName");
       // return EasyEsHelper.updateSelective(orchInstanceEsMapper, orchInstance, "batchNum", "instanceName");
        //return orchInstanceEsMapper.createIndex();
        String parentId = String.valueOf(MethodHandleUtil.getFieldValue(orchInstance, "parentId"));
        String instanceId = String.valueOf(MethodHandleUtil.getFieldValue(orchInstance, "instanceId"));
        return instanceId;
    }

    @GetMapping("/test")
    public Object test() throws InvocationTargetException, IllegalAccessException {
        //return EsUpdateWrapperUtils.updateFieldsById(orchInstanceEsMapper, orchInstance, "batchNum", "instanceName");
        // return EasyEsHelper.updateSelective(orchInstanceEsMapper, orchInstance, "batchNum", "instanceName");
        //return orchInstanceEsMapper.createIndex();
        Map<String, Object> map = new HashMap<>();
        map.put("a","g");
        Object dataList = JSONArray.parse(map.toString());

        return dataList;
    }

    @GetMapping("/select")
    public Object select(@RequestBody OrchInstance orchInstance) throws IOException {
        SearchSourceBuilder sourceBuilder = new SearchSourceBuilder();
        sourceBuilder.from(0);
        sourceBuilder.size(10);
        CollapseBuilder collapseBuilder = new CollapseBuilder("batchNum.keyword");
        sourceBuilder.collapse(collapseBuilder);
        sourceBuilder.sort("instanceId", SortOrder.ASC);
        SearchRequest searchRequest = new SearchRequest();
        searchRequest.source(sourceBuilder);
        searchRequest.indices("test_instance");
        SearchResponse searchResponse = orchInstanceEsMapper.search(searchRequest, RequestOptions.DEFAULT);
        return searchResponse;
    }

}

