package dev.mccue.pom;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Scm {
    String connection() default "";
    String developerConnection() default "";
    String url() default "";
}
