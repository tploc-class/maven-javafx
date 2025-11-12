# Maven JavaFX Starter

A minimal JavaFX 21 application built with Maven.

## Prerequisites
- Java 21 (JDK). Check with `java -version`.
- Maven 3.8+ (`mvn -v`).

## Run
```bash
mvn clean javafx:run
```

## Build Jar
```bash
mvn clean package
```
The produced JAR in `target/` will be modular but still requires JavaFX runtime modules on the module path when running manually.

## Notes
The `os-maven-plugin` automatically sets the correct JavaFX classifier for your platform (e.g. `mac-aarch64`). If you change Java versions, update the `maven.compiler.release` property.
