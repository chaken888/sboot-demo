package com.chaken.utils;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * @author he.chen@hand-china.com  2025/10/20 11:14
 */
public class MethodHandleUtil {
    private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();

    public static MethodHandle createGetter(Class<?> clazz, String propertyName) {
        try {
            /*String getterName = "get" + propertyName.substring(0, 1).toUpperCase() + propertyName.substring(1);
            MethodType getterType = MethodType.methodType(clazz.getDeclaredField(propertyName).getType());*/
            Field field = getFieldIncludingSuperclasses(clazz, propertyName);
            field.setAccessible(true);
            return LOOKUP.unreflectGetter(field);
        } catch (Exception e) {
            throw new RuntimeException("Failed to getter method", e);
        }
    }

    /**
     * 在类及其所有父类中查找指定字段（包括私有字段）
     * @param clazz 起始类
     * @param fieldName 字段名
     * @return 找到的Field对象
     * @throws NoSuchFieldException 如果在整个继承链中都未找到该字段
     */
    public static Field getFieldIncludingSuperclasses(Class<?> clazz, String fieldName) throws NoSuchFieldException {
        Class<?> currentClass = clazz;
        while (currentClass != null) { // 循环直到Object类（其父类为null）
            try {
                // 尝试在当前类获取该字段
                Field field = currentClass.getDeclaredField(fieldName);
                // 为使私有字段可访问，需要设置此属性
                field.setAccessible(true);
                return field;
            } catch (NoSuchFieldException e) {
                // 当前类未找到，尝试向其父类查找
                currentClass = currentClass.getSuperclass();
            }
        }
        throw new NoSuchFieldException("字段 '" + fieldName + "' 在类 " + clazz.getName() + " 及其父类中未找到。");
    }

    public static <T> Object getFieldValue(T entity, String propertyName) {
        try {
            // 实际项目中应考虑缓存Method对象
            MethodHandle nameGetter = createGetter(entity.getClass(), propertyName);
            return nameGetter.invoke(entity);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to get field value", e);
        }
    }
}
