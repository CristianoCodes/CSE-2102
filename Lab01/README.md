# CSE 2102 – Lab 01: Hybrid Vehicle

A Java implementation demonstrating multiple interface inheritance through a HybridVehicle class that implements both Gasoline and Electric interfaces, with unit tests as well.

## Project Structure

```
Lab01/
├── src/
│   ├── CarRunner.java
│   ├── Electric.java
│   ├── Gasoline.java
│   └── HybridVehicle.java
├── test/
│   └── HybridVehicleTest.java
├── lib/
│   ├── hamcrest-core-1.3.jar
│   └── junit-4.13.2.jar
├── docs/
│   ├── LabReport.md
│   └── ARCHITECTURE.md
└── bin/                        # git-ignored
```

## Running Program

### Prerequisites
- JDK 11 or newer

Please run all commands below inside the Lab01/ directory.

### 1. Compile
```bash
javac -d bin -cp "lib/*" src/*.java test/*.java
```

### 2. Run the program
```bash
java -cp bin CarRunner
```

### 3. Run the tests
```bash
# macOS / Linux / Codespaces
java -cp "bin:lib/*" org.junit.runner.JUnitCore HybridVehicleTest

# Windows (PowerShell)
java -cp "bin;lib/*" org.junit.runner.JUnitCore HybridVehicleTest
```