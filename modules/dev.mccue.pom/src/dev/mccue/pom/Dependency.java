package dev.mccue.pom;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Dependency {
    String groupId();
    String artifactId();
    String version();
}
