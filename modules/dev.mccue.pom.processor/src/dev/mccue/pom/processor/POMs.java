package dev.mccue.pom.processor;

import dev.mccue.pom.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

final class POMs {
    private POMs() {}

    private static Element toXMLHelper(
            Document document,
            Element parent,
            String name,
            String value
    ) {
        if (!"".equals(value)) {
            var element = document.createElement(name);
            element.setTextContent(value);
            parent.appendChild(element);
            return element;
        }
        return null;
    }

    public static String toXML(POM pom) {
        var documentFactory = DocumentBuilderFactory.newDefaultInstance();
        try {
            var document = documentFactory.newDocumentBuilder().newDocument();

            var project = document.createElement("project");
            project.setAttribute("xmlns", "http://maven.apache.org/POM/4.0.0");
            project.setAttribute("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance");
            project.setAttribute("xsi:schemaLocation", "http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd");
            document.appendChild(project);

            toXMLHelper(
                    document,
                    project,
                    "modelVersion",
                    pom.modelVersion()
            );

            toXMLHelper(
                    document,
                    project,
                    "groupId",
                    pom.groupId()
            );

            toXMLHelper(
                    document,
                    project,
                    "artifactId",
                    pom.artifactId()
            );

            toXMLHelper(
                    document,
                    project,
                    "version",
                    pom.version()
            );

            if (pom.properties().length != 0) {
                var propertiesElement = document.createElement("properties");
                for (var property : pom.properties()) {
                    var propertyElement = document.createElement(property.name());
                    propertyElement.setTextContent(property.value());
                    propertiesElement.appendChild(propertyElement);
                }
                project.appendChild(propertiesElement);
            }

            toXMLHelper(
                    document,
                    project,
                    "name",
                    pom.name()
            );

            toXMLHelper(
                    document,
                    project,
                    "description",
                    pom.description()
            );

            toXMLHelper(
                    document,
                    project,
                    "url",
                    pom.url()
            );

            toXMLHelper(
                    document,
                    project,
                    "packaging",
                    pom.packaging()
            );

            if (
                    !"".equals(pom.scm().connection()) ||
                            !"".equals(pom.scm().developerConnection()) ||
                            !"".equals(pom.scm().url())
            ) {
                var scm = document.createElement("scm");
                toXMLHelper(
                        document,
                        scm,
                        "connection",
                        pom.scm().connection()
                );
                toXMLHelper(
                        document,
                        scm,
                        "developerConnection",
                        pom.scm().developerConnection()
                );
                toXMLHelper(
                        document,
                        scm,
                        "url",
                        pom.scm().url()
                );
                project.appendChild(scm);
            }

            if (pom.developers().length != 0) {
                var developersElement = document.createElement("developers");

                for (var developer : pom.developers()) {
                    var developerElement = document.createElement("developer");
                    toXMLHelper(
                            document,
                            developerElement,
                            "name",
                            developer.name()
                    );
                    toXMLHelper(
                            document,
                            developerElement,
                            "email",
                            developer.email()
                    );
                    toXMLHelper(
                            document,
                            developerElement,
                            "organization",
                            developer.organization()
                    );
                    toXMLHelper(
                            document,
                            developerElement,
                            "organizationUrl",
                            developer.organizationUrl()
                    );
                    developersElement.appendChild(developerElement);
                }

                project.appendChild(developersElement);
            }

            if (pom.licenses().length != 0) {
                var licensesElement = document.createElement("licenses");
                for (var license : pom.licenses()) {
                    var licenseElement = document.createElement("license");
                    toXMLHelper(
                            document,
                            licenseElement,
                            "name",
                            license.name()
                    );

                    toXMLHelper(
                            document,
                            licenseElement,
                            "url",
                            license.url()
                    );

                    licensesElement.appendChild(licenseElement);
                }

                project.appendChild(licensesElement);
            }

            if (pom.dependencies().length != 0) {
                var dependenciesElement = document.createElement("dependencies");
                for (var dependency : pom.dependencies()) {
                    var dependencyElement = document.createElement("dependency");
                    toXMLHelper(
                            document,
                            dependencyElement,
                            "groupId",
                            dependency.groupId()
                    );
                    toXMLHelper(
                            document,
                            dependencyElement,
                            "artifactId",
                            dependency.artifactId()
                    );
                    toXMLHelper(
                            document,
                            dependencyElement,
                            "version",
                            dependency.version()
                    );
                    dependenciesElement.appendChild(dependencyElement);
                }
                project.appendChild(dependenciesElement);
            }

            var transformerFactory = TransformerFactory.newDefaultInstance();
            var transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty("indent", "yes");
            var source = new DOMSource(document);
            var baos = new ByteArrayOutputStream();
            var result = new StreamResult(baos);

            transformer.transform(source, result);

            Charset charset = StandardCharsets.UTF_8;
            for (var property : pom.properties()) {
                if (property.name().equals("project.build.sourceEncoding")) {
                    charset = Charset.forName(property.value());
                }
            }
            return baos.toString(charset);
        }
        catch (ParserConfigurationException | TransformerException e) {
            throw new IllegalStateException(e);
        }
    }
}
