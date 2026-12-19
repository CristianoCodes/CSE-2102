# Architecture Diagram

```mermaid
flowchart LR
    browser["Browser"]
    subgraph controller["Controller"]
        hc["HomeController<br/>GET /<br/>GET, POST /get-question<br/>GET /final"]
    end
    subgraph view["View (Thymeleaf templates)"]
        home["home.html"]
        question["question.html"]
        final["final.html"]
    end
    subgraph model["Model"]
        count["Count<br/>(session attribute)"]
        mystr["MyString"]
        gq["GetQuestion"]
        arr["ArrayQuestionsTrueFalse"]
        qtf["QuestionTrueFalse"]
    end
    browser -->|HTTP request| hc
    hc -->|renders| home
    hc -->|renders| question
    hc -->|renders| final
    hc --> count
    hc --> mystr
    hc --> gq
    gq --> arr
    arr -->|holds 5| qtf
    view -->|HTML response| browser
```