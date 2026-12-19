# Architecture Diagram

```mermaid
classDiagram
    class Pizza {
        <<abstract>>
        +prepare()* void
        +bake() void
        +cut() void
        +box() void
        +finished() void
    }
    class CheesePizza {
        +prepare() void
    }
    class GreekPizza {
        +prepare() void
    }
    class PepperoniPizza {
        +prepare() void
    }
    class GlutenFreePizza {
        +prepare() void
    }
    class PizzaFactory {
        +createPizza(String type) Pizza
    }
    class PizzaStore {
        -PizzaFactory factory
        +PizzaStore(PizzaFactory factory)
        +orderPizza(String type) Pizza
        +main(String[] args)$ void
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