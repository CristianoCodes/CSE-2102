# CSE 2102 – Lab 03: Basic Maven

Converting my original Lab 02 into Maven, with basic tests.

## Project Structure

```
Lab03/
├── README.md
├── pom.xml
├── .gitignore
├── src/
│   ├── main/java/p/
│   │   ├── Pizza.java
│   │   ├── CheesePizza.java
│   │   ├── GlutenFreePizza.java
│   │   ├── GreekPizza.java
│   │   ├── PepperoniPizza.java
│   │   ├── PizzaFactory.java
│   │   └── PizzaStore.java
│   └── test/java/p/
│       └── PizzaFactoryTest.java
├── docs/
│   ├── LabReport.md
│   └── ARCHITECTURE.md
└── target/                        # git-ignored
```

## Running Program

### Prerequisites
- JDK 17 or newer
- Maven

Please run all commands below inside the Lab03/ directory.

### 1. Compile
```bash
mvn clean compile
```

### 2. Run the program
```bash
mvn exec:java
```

### 3. Run the tests
```bash
mvn test
```