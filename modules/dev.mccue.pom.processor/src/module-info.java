import dev.mccue.pom.*;
import dev.mccue.pom.processor.POMProcessor;

import javax.annotation.processing.Processor;

import dev.mccue.pom.POM;

@POM(
        groupId = "dev.mccue",
        artifactId = "pom-processor",
        version = "2025.02.04",
        name = "pom",
        description = "Annotation Processor for generating pom.xml and related files",
        url = "https://github.com/bowbahdoe/pom",
        developers = {
                @Developer(
                        name = "Ethan McCue",
                        email = "ethan@mccue.dev",
                        organization = "McCue Software Solutions",
                        organizationUrl = "https://www.mccue.dev"
                )
        },
        licenses = {
                @License(
                        name = "Apache License, Version 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                )
        },
        scm = @Scm(
                connection = "scm:git:git://github.com/bowbahdoe/pom.git",
                developerConnection = "scm:git:ssh://github.com:bowbahdoe/pom.git",
                url = "https://github.com/bowbahdoe/pom/tree/main"
        ),
        dependencies = {
                @Dependency(
                        groupId = "dev.mccue",
                        artifactId = "pom",
                        version = "2025.02.04"
                )
        }
)
module dev.mccue.pom.processor {
    requires dev.mccue.pom;
    requires jdk.compiler;
    requires java.xml;

    provides Processor with POMProcessor;
}
