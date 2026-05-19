# Java 26 Features Exploration

This project is a sandbox for exploring and testing the latest features introduced in Java 26. It serves as a playground to understand new language syntax, APIs, and JVM enhancements.

## 🚀 Current Status

The project is in its early stages, focusing on the newly introduced **Lazy Constants and Collections**.

### Explored Features:
- **LazyConstant**: Utilizing `LazyConstant<T>` for deferred initialization of constants until their first use.
- **Lazy Lists**: Using `List.ofLazy()` to create lists where elements are computed on-demand and cached.
- **Lazy Maps**: Using `Map.ofLazy()` for key-value pairs where values are initialized only upon access.

## 🛠️ Prerequisites

- **JDK 26**: Ensure you have the latest JDK 26 installed.
- **Maven**: For building and managing dependencies.

## 🏃 How to Run

Some of the Java 26 features are in preview, you need to enable them during compilation and execution.

### Using Maven
The `pom.xml` is already configured with `--enable-preview`. You can run the project using:

```bash
mvn compile exec:java -Dexec.mainClass="dev.nkaljo.Main"
```

### Manual Compilation
```bash
javac --enable-preview --release 26 src/main/java/dev/nkaljo/Main.java
java --enable-preview dev.nkaljo.Main
```

## 📅 Roadmap (Future Exploration)

As Java 26 matures and more JEPs (JDK Enhancement Proposals) are integrated, this project will expand to cover:

- [ ] **Pattern Matching Enhancements**: Further refinements to switch expressions and record patterns.
- [ ] **Project Loom (Virtual Threads) Updates**: Any new concurrency primitives or optimizations.
- [ ] **Project Panama (Foreign Function & Memory API)**: Improved interoperability with native code.
- [ ] **Stream API Improvements**: New intermediate or terminal operations.
- [ ] **Vector API**: Performance testing for data-parallel operations.
- [ ] **JVM Performance Tuning**: Experimenting with new GC or JIT compiler flags.
