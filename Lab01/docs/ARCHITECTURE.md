# Architecture Diagram

```mermaid
classDiagram
    class Gasoline {
        <<interface>>
        +calcMPG(double miles, double gallons) double
        +setCostPerGallon(double cost) void
        +getCostPerGallon() double
    }
    class Electric {
        <<interface>>
        +calcMPW(double miles, double kWh) double
        +setCostPerKWh(double cost) void
        +getCostPerKWh() double
    }
    class HybridVehicle {
        -double costPerGallon
        -double costPerKWh
        +calcMPG(double miles, double gallons) double
        +calcMPW(double miles, double kWh) double
        +setCostPerGallon(double cost) void
        +getCostPerGallon() double
        +setCostPerKWh(double cost) void
        +getCostPerKWh() double
    }
    class CarRunner {
        +main(String[] args)$ void
    }
    Gasoline <|.. HybridVehicle
    Electric <|.. HybridVehicle
    CarRunner ..> HybridVehicle : creates and uses
```