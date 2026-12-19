# Architecture Diagram

```mermaid
flowchart TB
    html["index.html"] --> idx["index.jsx<br/>(React root, index.css)"] --> app["App.jsx<br/>(BrowserRouter)"]
    subgraph view["View: components"]
        quiz["Quiz.jsx<br/>route /"]
        score["Score.jsx<br/>route /score"]
    end
    subgraph controller["Controller"]
        qc["quizController.js<br/>recordAnswer, getScore, getCount"]
    end
    subgraph model["Model"]
        json[("basic_questions.json<br/>10 questions")]
    end
    app -->|"/"| quiz
    app -->|"/score"| score
    quiz -->|records answers| qc
    quiz -->|reads questions| json
    quiz -->|"navigate with score (router state)"| score
    score -->|total question count| json
```