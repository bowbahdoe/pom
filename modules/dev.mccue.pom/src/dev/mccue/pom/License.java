package dev.mccue.pom;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface License {
    String name() default "";
    String url() default "";
}
