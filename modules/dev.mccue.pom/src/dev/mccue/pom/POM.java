package dev.mccue.pom;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.MODULE)
@Retention(RetentionPolicy.RUNTIME)
public @interface POM {
    String modelVersion() default "4.0.0";
    String groupId();
    String artifactId();
    String version();

    /// Properties to inject into the POM
    Property[] properties() default {
        @Property(name = "project.build.sourceEncoding", value = "UTF-8")
    };

    Dependency[] dependencies() default {};

    String name() default "";

    String description() default "";
    String url() default "";

    String packaging() default "jar";


    Developer[] developers() default {};

    License[] licenses() default {};

    Scm scm() default @Scm();
}
