# Architecture Diagram

```mermaid
flowchart LR
    sub["Subscriber<br/>(curl)"]
    pub["Publisher<br/>(curl)"]
    subgraph app["app.py: Flask app (127.0.0.1:5000)"]
        addSub["POST /add-subscriber"]
        delSub["DELETE /delete-subscriber"]
        listSubs["GET /list-subscribers"]
        notify["POST /update-and-notify"]
        store[("In-memory state<br/>subscribers {name: URI}<br/>subject")]
    end
    out["Console output<br/>Notifying name at URI..."]
    sub --> addSub
    sub --> delSub
    sub --> listSubs
    pub --> notify
    addSub -->|writes| store
    delSub -->|removes from| store
    listSubs -->|reads| store
    notify -->|updates subject, reads subscribers| store
    notify -->|for each subscriber| out
```