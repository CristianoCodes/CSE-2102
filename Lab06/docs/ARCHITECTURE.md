# Architecture Diagram

```mermaid
flowchart LR
    client["HTTP client<br/>(curl)"]
    subgraph boot["Spring Boot app: DemoApplication (port 8081)"]
        ds["DispatcherServlet<br/>(Spring MVC)"]
        subgraph ctl["MyRestController (@RestController)"]
            root["GET /"]
            hi["POST /say-hi-back"]
            email["POST /email-address-valid"]
            pw["POST /password-quality"]
        end
    end
    tests["DemoApplicationTests<br/>(JUnit 5)"]
    client -->|HTTP request| ds
    ds --> root
    ds --> hi
    ds --> email
    ds --> pw
    tests -.->|calls controller methods| ctl
```