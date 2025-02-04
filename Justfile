
compile:
    rm -rf build
    javac --module-source-path "./modules/*/src" \
      --module dev.mccue.pom,dev.mccue.pom.processor \
      -d build/temp
    javac --module-version 2025.02.04 \
        --module-source-path "./modules/*/src" \
        --module dev.mccue.pom,dev.mccue.pom.processor,dev.mccue.example \
        -d build/classes \
        -s build/sources \
        --processor-module-path build/temp

    javadoc \
        -quiet \
        --module-source-path "./modules/*/src" \
        --module dev.mccue.pom \
        -d build/javadoc/dev.mccue.pom
    jar \
        --create \
        --file build/jar/dev.mccue.pom.jar \
        -C build/classes/dev.mccue.pom .
    jstage \
        --output build/staging \
        --pom build/sources/dev.mccue.pom/pom.xml \
        --artifact build/jar/dev.mccue.pom.jar
    jstage \
        --output build/staging \
        --pom build/sources/dev.mccue.pom/pom.xml \
        --artifact modules/dev.mccue.pom/src \
        --classifier sources
    jstage \
        --output build/staging \
        --pom build/sources/dev.mccue.pom/pom.xml \
        --artifact build/javadoc/dev.mccue.pom \
        --classifier javadoc

    javadoc \
        -quiet \
        --module-source-path "./modules/*/src" \
        --module dev.mccue.pom.processor \
        -d build/javadoc/dev.mccue.pom.processor
    jar \
        --create \
        --file build/jar/dev.mccue.pom.processor.jar \
        -C build/classes/dev.mccue.pom.processor . \
        -C modules/dev.mccue.pom.processor/res .
    jstage \
        --output build/staging \
        --pom build/sources/dev.mccue.pom.processor/pom.xml \
        --artifact build/jar/dev.mccue.pom.processor.jar
    jstage \
        --output build/staging \
        --pom build/sources/dev.mccue.pom.processor/pom.xml \
        --artifact modules/dev.mccue.pom.processor/src \
        --classifier sources
    jstage \
        --output build/staging \
        --pom build/sources/dev.mccue.pom.processor/pom.xml \
        --artifact build/javadoc/dev.mccue.pom.processor \
        --classifier javadoc

deploy: compile
    jreleaser deploy --output-directory build