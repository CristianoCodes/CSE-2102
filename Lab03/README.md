# CSE 2102 – Lab 03: Factory Pattern

Converting my original Lab 02 into Maven, with basic tests.

## Project Structure

```
Lab03/
├── README.md
├── pom.xml                       # Maven build configuration
├── .gitignore
├── docs/                         # Documentation and media
│   ├── LabReport.md
│   └── demo.mp4
├── src/                          # Main source files
│   ├── main/java/p/
│   │   ├── Pizza.java
│   │   ├── CheesePizza.java
│   │   ├── GlutenFreePizza.java
│   │   ├── GreekPizza.java
│   │   ├── PepperoniPizza.java
│   │   ├── PizzaFactory.java
│   │   └── PizzaStore.java
│   └── test/java/p/
│       └── PizzaFactoryTest.java # JUnit 4 tests for the factory
└── target/                       # git-ignored
```

## Running Program

### Prerequisites
- JDK 17 or newer (check with `java -version`)
- Apache Maven 3.9 or newer (check with `mvn -version`)

Please run all commands below inside the Lab03/ directory.

### 1. Compile

```bash
mvn clean compile
```

### 2. Run the Program

```bash
mvn exec:java
```

### 3. Run Unit Tests

```bash
mvn test
```