package com.chaken.utils;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Optional;

import com.chaken.entity.OrchInstance;
import org.apache.commons.lang3.tuple.MutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.dromara.easyes.common.params.SFunction;
import org.dromara.easyes.common.utils.ExceptionUtils;
import org.dromara.easyes.core.biz.EntityInfo;
import org.dromara.easyes.core.cache.BaseCache;
import org.dromara.easyes.core.conditions.update.LambdaEsUpdateWrapper;
import org.dromara.easyes.core.kernel.BaseEsMapper;
import org.dromara.easyes.core.toolkit.EntityInfoHelper;

/**
 * @author he.chen@hand-china.com  2025/10/17 15:17
 */
public class EasyEsHelper {

    public static  <T> int updateSelective(BaseEsMapper<T> esMapper,
                               T entity,
                               String... fields) throws InvocationTargetException, IllegalAccessException {
        LambdaEsUpdateWrapper<T> wrapper = new LambdaEsUpdateWrapper<>();

        // 设置ID条件
        MutablePair<String, String> idField = getIdValue(entity);
        wrapper.eq(idField.getLeft(), idField.getRight());

        // 设置更新字段
        for (String fieldName : fields) {
            Method invokeMethod = BaseCache.getterMethod(entity.getClass(), fieldName);
            Object fieldValue = invokeMethod.invoke(entity);
           // Object fieldValue = MethodHandleUtil.getFieldValue(entity, fieldName);
            wrapper.set(fieldName, fieldValue);
        }

        return esMapper.update(null, wrapper);
    }

    /**
     * 获取实体对象的id值
     *
     * @param entity 实体对象
     * @return id值
     */
    private <T> String getIdField(T entity) {
        EntityInfo entityInfo = EntityInfoHelper.getEntityInfo(entity.getClass());
        return Optional.ofNullable(entityInfo.getKeyField())
                .orElseThrow(() -> ExceptionUtils.eee("the entity id field not found"))
                .getName();
    }

    /**
     * 获取实体对象的id值
     *
     * @param entity 实体对象
     * @return id值
     */
    private static  <T> MutablePair<String, String> getIdValue(T entity) {
        try {
            EntityInfo entityInfo = EntityInfoHelper.getEntityInfo(entity.getClass());
            Field keyField = Optional.ofNullable(entityInfo.getKeyField())
                    .orElseThrow(() -> ExceptionUtils.eee("the entity id field not found"));
            Object value = keyField.get(entity);
            String idValue =  Optional.ofNullable(value)
                    .map(Object::toString)
                    .orElseThrow(() -> ExceptionUtils.eee("the entity id must not be null"));
            return new MutablePair<>(keyField.getName(), idValue);
        } catch (IllegalAccessException e) {
            throw ExceptionUtils.eee("get id value exception", e);
        }
    }
}
