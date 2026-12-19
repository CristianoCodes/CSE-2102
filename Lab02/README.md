# CSE 2102 – Lab 02: Factory Pattern

A Java implementation demonstrating the factory pattern with a `PizzaFactory` class, with some unit tests as well.

## Project Structure

```text
Lab02/
├── README.md
├── .gitignore
├── src/                        # Main source files
│   ├── CheesePizza.java
│   ├── GlutenFreePizza.java
│   ├── GreekPizza.java
│   ├── PepperoniPizza.java
│   ├── Pizza.java
│   ├── PizzaFactory.java
│   └── PizzaStore.java
├── test/                       # JUnit test suite
│   └── PizzaFactoryTest.java
├── lib/                        # External dependencies
│   ├── hamcrest-core-1.3.jar
│   └── junit-4.13.2.jar
├── docs/                       # Documentation and media
│   ├── LabReport.md
│   └── demo.mp4
└── bin/                        # Compiled .class files (git-ignored)
```

## Running Program

Please run all commands below inside the Lab02/ directory.

### 1. Compile

```bash
javac -d bin -cp "lib/*" src/*.java test/*.java
```

### 2. Run the Program

```bash
java -cp bin PizzaStore
```

### 3. Run Unit Tests
Execute the JUnit 4 test suite:

```bash
# macOS / Linux / Codespaces
java -cp "bin:lib/*" org.junit.runner.JUnitCore PizzaFactoryTest

# Windows (PowerShell)
java -cp "bin;lib/*" org.junit.runner.JUnitCore PizzaFactoryTest
```