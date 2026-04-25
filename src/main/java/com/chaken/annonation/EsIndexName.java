package com.chaken.annonation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * ES索引注解
 *
 * @author he.chen@hand-china.com
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
public @interface EsIndexName {

    /**
     * 实体对应的索引名
     *
     * @return 默认为空
     */
    String value() default "";
}
