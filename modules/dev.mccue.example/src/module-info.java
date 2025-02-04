import dev.mccue.pom.Dependency;
import dev.mccue.pom.POM;

@POM(
        groupId = "dev.mccue",
        artifactId = "example",
        version = "1.0.0",
        dependencies = {
                @Dependency(
                        groupId = "dev.mccue",
                        artifactId = "apple",
                        version = "1.0.0"
                )
        }
)
module dev.mccue.example {
    requires static dev.mccue.pom;
}