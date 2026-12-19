# Architecture Diagram

```mermaid
classDiagram
    namespace p {
        class Pizza {
            <<abstract>>
            +prepare()* void
            +bake() void
            +cut() void
            +box() void
            +finished() void
        }
        class CheesePizza
        class GreekPizza
        class PepperoniPizza
        class GlutenFreePizza
        class PizzaFactory {
            +createPizza(String type) Pizza
        }
        class PizzaStore {
            -PizzaFactory factory
            +orderPizza(String type) Pizza
            +main(String[] args)$ void
        }
    }
    Pizza <|-- CheesePizza
    Pizza <|-- GreekPizza
    Pizza <|-- PepperoniPizza
    Pizza <|-- GlutenFreePizza
    PizzaStore --> PizzaFactory : uses
    PizzaStore ..> Pizza : orders
    PizzaFactory ..> CheesePizza : creates
    PizzaFactory ..> GreekPizza : creates
    PizzaFactory ..> PepperoniPizza : creates
    PizzaFactory ..> GlutenFreePizza : creates
```

## Maven Build Layout

```mermaid
flowchart LR
    pom["pom.xml<br/>(JUnit 4.13.2, exec plugin)"]
    main["src/main/java/p<br/>Pizza classes"]
    test["src/test/java/p<br/>PizzaFactoryTest"]
    store["p.PizzaStore<br/>(main class)"]
    pom -->|mvn compile| main
    pom -->|mvn test| test
    test -->|tests| main
    main -->|contains| store
    pom -->|"mvn exec:java"| store
```