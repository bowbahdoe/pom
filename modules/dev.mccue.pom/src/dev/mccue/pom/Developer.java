package dev.mccue.pom;


import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Developer {
    String name() default "";
    String email() default "";
    String organization() default "";
    String organizationUrl() default "";
}
