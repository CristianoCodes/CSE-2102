# Architecture Diagram

```mermaid
flowchart LR
    client["client.py<br/>(httpx)"]
    curl["curl / browser"]
    tests["tests/test_server.py<br/>(Flask test client)"]
    subgraph server["server.py: Flask app (127.0.0.1:5001)"]
        root["GET /"]
        greeting["GET /greeting"]
        submit["POST /submit"]
        factors["GET /factors?inINT=n"]
        td["trial_division(n)"]
    end
    client -->|HTTP request| factors
    curl -->|HTTP request| root
    curl --> greeting
    curl --> submit
    curl --> factors
    factors --> td
    tests -.-> server
    server -->|JSON response| client
```