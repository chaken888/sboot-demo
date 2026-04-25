package com.chaken.entity;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.alibaba.fastjson2.JSONObject;
import com.chaken.annonation.EsIndexId;
import com.chaken.annonation.EsIndexName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.apache.commons.lang3.StringUtils;

import org.dromara.easyes.annotation.IndexField;
import org.dromara.easyes.annotation.IndexId;
import org.dromara.easyes.annotation.IndexName;
import org.dromara.easyes.annotation.rely.IdType;
import org.dromara.easyes.common.params.SFunction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.util.DigestUtils;


/**
 * 服务编排实例
 *
 * @author aaron.yi 2020-06-04 18:50:33
 */


@IndexName(value = "test_instance")
public class OrchInstance extends AuditDomain{

    private static final Logger logger = LoggerFactory.getLogger(OrchInstance.class);


    //
    // 业务方法(按public protected private顺序排列)
    // ------------------------------------------------------------------------------


    @IndexId(type = IdType.CUSTOMIZE)
    private Long esId;

    //@IndexField
    private Long instanceId;

    @IndexField
    private String instanceName;
   // @IndexField
   @IndexField(exist = false)
    private Integer timeout;
    private String batchNum;
    private Long parentInstanceId;
    private String levelPath;

    private LocalDateTime endTime;



    public static class FieldFunctionRegistry {
        private static final Map<String, SFunction<OrchInstance, ?>> MAPPINGS = new HashMap<>();

        static {
            MAPPINGS.put("batchNum", OrchInstance::getBatchNum);
            MAPPINGS.put("instanceName", OrchInstance::getInstanceName);
            MAPPINGS.put("esId", OrchInstance::getEsId);
        }

        @SuppressWarnings("unchecked")
        public static <T, R> SFunction<T, R> getFunction(String fieldName) {
            if (!MAPPINGS.containsKey(fieldName)) {
                throw new IllegalArgumentException("No function registered for field: " + fieldName);
            }
            return (SFunction<T, R>) MAPPINGS.get(fieldName);
        }
    }

    public Long getEsId() {
        return esId;
    }

    public void setEsId(Long esId) {
        this.esId = esId;
    }

    public Long getInstanceId() {
        return instanceId;
    }

    public void setInstanceId(Long instanceId) {
        this.instanceId = instanceId;
    }

    public String getInstanceName() {
        return instanceName;
    }

    public void setInstanceName(String instanceName) {
        this.instanceName = instanceName;
    }



    public Integer getTimeout() {
        return timeout;
    }

    public void setTimeout(Integer timeout) {
        this.timeout = timeout;
    }

    public String getBatchNum() {
        return batchNum;
    }

    public void setBatchNum(String batchNum) {
        this.batchNum = batchNum;
    }

    public Long getParentInstanceId() {
        return parentInstanceId;
    }

    public void setParentInstanceId(Long parentInstanceId) {
        this.parentInstanceId = parentInstanceId;
    }

    public String getLevelPath() {
        return levelPath;
    }

    public void setLevelPath(String levelPath) {
        this.levelPath = levelPath;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return "OrchInstance{" +
                "instanceId=" + instanceId +
                ", instanceName='" + instanceName + '\'' +
                ", timeout=" + timeout +
                '}';
    }
}