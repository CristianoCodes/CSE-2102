# Architecture Diagram

```mermaid
classDiagram
    class Student {
        <<interface>>
    }
    Student <|.. SuperStudent
    Student <|.. TeachingAssistant
    FactoryTwin --> SuperStudent : creates
    FactoryTwin --> TeachingAssistant : creates
```