# Java Concept and LLD

A growing collection of small Java examples for learning core programming concepts and building a foundation for low-level design (LLD). Each example is organized by topic and can be run independently.

## Topics covered

- **Object-oriented programming:** object orientation, increment and decrement, value and reference assignment, instance and local variables, and method overloading.
- **Arrays:** one-dimensional, two-dimensional, three-dimensional, and jagged arrays.
- **Strings:** string creation, comparison, references, the string constant pool, and concatenation.

## Project structure

```text
src/main/java/ashwin/lld/
├── p01_oopl/     # Object-oriented programming examples
├── p02_arrays/  # Array examples
└── p03_strings/ # String examples
```

## Requirements

- JDK 8 or later
- Apache Maven

The Maven project targets Java 8 and currently uses no external dependencies.

## Build

From the project root, run:

```bash
mvn compile
```

Each source file contains a `main` method. You can run an example from your IDE or compile the project and launch a class from `target/classes`, for example:

```bash
java -cp target/classes ashwin.lld.p01_oopl.P01_ObjectOrientation
```

This repository currently focuses on Java fundamentals; dedicated LLD examples can be added as the collection grows.
