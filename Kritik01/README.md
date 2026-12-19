# CSE 2102 – Kritik 01: Digital Twins

A factory that creates SuperStudent and TeachingAssistant objects and makes independent copies of them, using the Factory and Prototype patterns.

## Project Structure

```
Kritik01/
├── lib/
│   ├── hamcrest-core-1.3.jar
│   └── junit-4.13.2.jar
├── src/
│   ├── FactoryTwin.java
│   ├── Student.java
│   ├── SuperStudent.java
│   └── TeachingAssistant.java
├── test/
│   └── FactoryTwinTest.java
├── docs/
│   ├── KritikReport.md
│   └── ARCHITECTURE.md
├── bin/                        # git-ignored
├── .gitignore
└── README.md
```

## Running Program

### Prerequisites
- JDK 11 or newer

Please run all commands below inside the Kritik01/ directory.

### 1. Compile the program
```bash
javac -d bin src/*.java
```

### 2. Compile the tests
```bash
# macOS / Linux / Codespaces
javac -cp "bin:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar" -d bin test/*.java

# Windows (PowerShell)
javac -cp "bin;lib/junit-4.13.2.jar;lib/hamcrest-core-1.3.jar" -d bin test/*.java
```

### 3. Run the tests
```bash
# macOS / Linux / Codespaces
java -cp "bin:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore FactoryTwinTest

# Windows (PowerShell)
java -cp "bin;lib/junit-4.13.2.jar;lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore FactoryTwinTest
```