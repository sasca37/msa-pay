package com.pay.common;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.springframework.core.annotation.AliasFor;
import org.springframework.stereotype.Component;

/**
 * Author         : sasca37
 * Date           : 2025. 7. 19.
 * Description    : ExternalSystemAdapter 임을 명시하는 어노테이션
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * ===========================================================
 * 2025. 7. 19.     sasca37       최초 생성
 */

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component
public @interface ExternalSystemAdapter {

	@AliasFor(annotation = Component.class)
	String value() default "";
}