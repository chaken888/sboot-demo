package com.chaken.utils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.dromara.easyes.common.params.SFunction;
import org.dromara.easyes.core.conditions.update.LambdaEsUpdateWrapper;
import org.dromara.easyes.core.kernel.BaseEsMapper;

/**
 * @author he.chen@hand-china.com  2025/10/17 14:10
 */
public class EsUpdateWrapperUtils {

    private static final ConcurrentMap<Class<?>, ConcurrentMap<String, FieldAccessor>> CACHE = new ConcurrentHashMap<>();

    public static <T> int updateFieldsById(BaseEsMapper<T> mapper, T entity, String... fieldNames) {
        Class<?> entityClass = entity.getClass();

        LambdaEsUpdateWrapper<T> wrapper = new LambdaEsUpdateWrapper<>();

        FieldAccessor idAccessor = getFieldAccessor(entityClass, "esId");
        wrapper.eq(idAccessor.getFunction(), idAccessor.getValue(entity));

        // 处理更新字段
        for (String fieldName : fieldNames) {
            FieldAccessor accessor = getFieldAccessor(entityClass, fieldName);
            wrapper.set(accessor.getFunction(), accessor.getValue(entity));
        }

        return mapper.update(null, wrapper);
    }

    private static FieldAccessor getFieldAccessor(Class<?> entityClass, String fieldName) {
        return CACHE.computeIfAbsent(entityClass, k -> new ConcurrentHashMap<>())
                .computeIfAbsent(fieldName, fn -> createFieldAccessor(entityClass, fn));
    }

    private static FieldAccessor createFieldAccessor(Class<?> entityClass, String fieldName) {
        try {
            Field field = entityClass.getDeclaredField(fieldName);
            field.setAccessible(true);

            Method getter = entityClass.getMethod("get" +
                    fieldName.substring(0, 1).toUpperCase() +
                    fieldName.substring(1));

            @SuppressWarnings("unchecked")
            SFunction<Object, Object> function = entity -> {
                try {
                    return getter.invoke(entity);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            };

            return new FieldAccessor(field, function);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create field accessor for: " + fieldName, e);
        }
    }

    private static class FieldAccessor {
        private final Field field;
        private final SFunction<Object, Object> function;

        FieldAccessor(Field field, SFunction<Object, Object> function) {
            this.field = field;
            this.function = function;
        }

        @SuppressWarnings("unchecked")
        public <T, R> SFunction<T, R> getFunction() {
            return (SFunction<T, R>) function;
        }

        public Object getValue(Object entity) {
            try {
                return field.get(entity);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
