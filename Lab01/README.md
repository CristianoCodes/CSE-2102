# CSE 2102 – Lab 01: Hybrid Vehicle

A Java implementation demonstrating multiple interface inheritance through a `HybridVehicle` class that implements both `Gasoline` and `Electric` interfaces, complete with unit tests.

## Project Structure

```text
Lab01/
├── src/                        # Main source files
│   ├── CarRunner.java
│   ├── Electric.java
│   ├── Gasoline.java
│   └── HybridVehicle.java
├── test/                       # JUnit test suite
│   └── HybridVehicleTest.java
├── lib/                        # External dependencies
│   ├── hamcrest-core-1.3.jar
│   └── junit-4.13.2.jar
├── docs/                       # Documentation and media
│   ├── LabReport.md
│   └── demo.mp4
└── bin/                        # Compiled .class files (git-ignored)
```

## Running Program

Please run all commands below inside the Lab01/ directory.

### 1. Compile

```bash
javac -d bin -cp "lib/*" src/*.java test/*.java
```

### 2. Run the Program

```bash
java -cp bin CarRunner
```

### 3. Run Unit Tests
Execute the JUnit 4 test suite:

```bash
# macOS / Linux / Codespaces
java -cp "bin:lib/*" org.junit.runner.JUnitCore HybridVehicleTest

# Windows (PowerShell)
java -cp "bin;lib/*" org.junit.runner.JUnitCore HybridVehicleTest
```