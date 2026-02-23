package projekt.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = StartWithUppercaseValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface StartWithUppercase {
    String message() default "Musi zaczynać się z wielkiej litery";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
