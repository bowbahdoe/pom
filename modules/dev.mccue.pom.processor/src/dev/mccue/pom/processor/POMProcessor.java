package dev.mccue.pom.processor;

import dev.mccue.pom.POM;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.*;
import javax.tools.Diagnostic;
import javax.tools.StandardLocation;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

/**
 * Annotation processor that handles {@link dev.mccue.pom.POM} annotations.
 */
public final class POMProcessor extends AbstractProcessor {
    @Override
    public SourceVersion getSupportedSourceVersion() {
        return SourceVersion.latest();
    }

    @Override
    public Set<String> getSupportedAnnotationTypes() {
        return Set.of("dev.mccue.pom.POM");
    }

    @Override
    public boolean process(
            Set<? extends TypeElement> annotations,
            RoundEnvironment roundEnv
    ) {
        var filer = this.processingEnv.getFiler();
        var messager = this.processingEnv.getMessager();

        Set<? extends Element> elements = roundEnv.getElementsAnnotatedWith(POM.class);
        for (var element : elements) {
            if (!(element instanceof ModuleElement moduleElement)) {
                messager.printMessage(
                        Diagnostic.Kind.ERROR,
                        "The @POM annotation should only be placeable on modules.",
                        element
                );
            } else {
                var pomAnnotation = moduleElement.getAnnotation(POM.class);
                var pomString = POMs.toXML(pomAnnotation);

                var properties = new Properties();
                properties.put("groupId", pomAnnotation.groupId());
                properties.put("artifactId", pomAnnotation.artifactId());
                properties.put("version", pomAnnotation.version());

                try {
                    var file = filer.createResource(
                            StandardLocation.CLASS_OUTPUT,
                            moduleElement.getQualifiedName() + "/",
                            "META-INF/maven/" + pomAnnotation.groupId() + "/" + pomAnnotation.artifactId() + "/pom.xml",
                            element
                    );
                    try (var writer = file.openWriter()) {
                        writer.append(pomString);
                    }

                    file = filer.createResource(
                            StandardLocation.CLASS_OUTPUT,
                            moduleElement.getQualifiedName() + "/",
                            "META-INF/maven/" + pomAnnotation.groupId() + "/" + pomAnnotation.artifactId() + "/pom.properties",
                            element
                    );

                    try (var writer = file.openWriter()) {
                        properties.store(
                                writer,
                                "Created by dev.mccue.pom.processor version "
                                        + POMProcessor.class.getModule()
                                            .getAnnotation(POM.class).version()
                        );
                    }

                    file = filer.createResource(
                            StandardLocation.SOURCE_OUTPUT,
                            moduleElement.getQualifiedName() + "/",
                            "pom.xml",
                            element
                    );
                    try (var writer = file.openWriter()) {
                        writer.append(pomString);
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        return true;
    }
}