package com.chaken.utils;

import java.util.HashMap;
import java.util.Map;

import com.chaken.entity.OrchInstance;
import org.dromara.easyes.common.params.SFunction;

/**
 * @author he.chen@hand-china.com  2025/10/17 15:10
 */
public class OrchInstanceFieldFunctionRegistry {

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
