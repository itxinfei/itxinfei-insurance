package com.itxinfei.insurance.insurance.validator.anno;

/**
 * IdentityCard
 *
 * @describe: TODO
 * @date: 2022/12/28 10:10
 */
import com.itxinfei.insurance.insurance.validator.IdentityCardValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = IdentityCardValidator.class)
@Documented
public @interface IdentityCard {
    String message() default "错误的身份证号类型";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

