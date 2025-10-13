# 🧩 ObjectContainer — Java Utility Class with Tests

This project implements a **generic ObjectContainer** in Java —  
a lightweight container designed to store, manage, and access objects efficiently.  
It also includes a **JUnit test suite** that verifies correctness and performance.

---

## ✨ Features

- Generic container implementation (`ObjectContainer.java`)
- Comprehensive unit tests (`ObjectContainerTest.java`)
- Uses **JUnit** for automated testing
- Supports automatic **Javadoc** documentation generation via Maven
- Simple structure and easy integration into any Java project

---

## 🛠️ Requirements

- Java 11 or higher  
- Maven 3.6+  

---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/fleekwy/dynamic-container.git
cd object-container
```

### 2. Build the project

```bash
mvn clean compile
```

### 3. Run tests

You can run the unit tests included in `ObjectContainerTest.java` with Maven:

```bash
mvn test
```

All tests are written using **JUnit**, and their results will be shown in the console.

---

## 📚 Generate Javadoc Documentation

You can automatically generate the project’s Java documentation with the following command:

```bash
mvn javadoc:javadoc
```

The generated HTML documentation will appear in:

```
target/site/apidocs/
```

Open `index.html` in your browser to explore the Javadoc.

---

## 📁 Project Structure

```
.
├── src/
│   ├── main/java/
│   │   └── ObjectContainer.java         # Main container implementation
│   └── test/java/
│       └── ObjectContainerTest.java     # Unit tests using JUnit
│
├── pom.xml                              # Maven build configuration
└── README.md
```

---

## Example Usage

```java
ObjectContainer<String> container = new ObjectContainer<>();
container.add("Hello");
container.add("World");

System.out.println(container.get(0)); // prints "Hello"
System.out.println(container.size()); // prints container size
```

---

## Running Tests

Run all tests from the command line:

```bash
mvn test
```

Maven will automatically compile the test classes and display test results in the terminal.

---
