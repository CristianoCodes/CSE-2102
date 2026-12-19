# CSE 2102 – Kritik 01: Digital Twins

I created a factory called FactoryTwin that makes instances of two classes: SuperStudent and TeachingAssistant. It has an interface called Student. I also added tests.

## Project Structure

```
Lab-Digital-Twins/
├── lib/                        # Main source files
│   ├── hamcrest-core-1.3.jar
│   └── junit-4.13.2.jar
├── src/
│   ├── FactoryTwin.java
│   ├── Student.java
│   ├── SuperStudent.java
│   └── TeachingAssistant.java
├── test/                       # JUnit test suite
│   └── FactoryTwinTest.java
├── bin/                        # Compiled .class files (git-ignored)
├── .gitignore
└── README.md
```

## Running Program

### Prerequisites
- JDK 11 or newer

### 1. Compile the main program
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