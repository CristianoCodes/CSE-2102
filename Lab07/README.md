# CSE 2102 – Lab 07: Thymeleaf Quiz

Completing the quiz I was provided. I made the website look better and added a second page and a retry button along with a score counter. I also made it so that each time you answer a question, it instantly tells you if you were right or wrong.

## Project Structure

```
Lab07/
├── .devcontainer/
│   └── devcontainer.json
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties # Maven Wrapper configuration
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── WebsiteApplication.java
│   │   │   ├── controller/
│   │   │   │   └── HomeController.java
│   │   │   └── model/
│   │   │       ├── Count.java
│   │   │       ├── GetQuestion.java
│   │   │       ├── MyString.java
│   │   │       └── questions/
│   │   │           ├── ArrayQuestionsTrueFalse.java
│   │   │           ├── CurrentQuestionTrueFalse.java
│   │   │           └── QuestionTrueFalse.java
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── home.html
│   │       │   ├── question.html
│   │       │   └── final.html
│   │       └── application.properties
│   └── test/java/com/example/demo/
│       ├── WebsiteApplicationTests.java
│       └── model/
│           └── QuestionModelTest.java
├── docs/
│   ├── LabReport.md
│   └── ARCHITECTURE.md
├── target/                                  # git-ignored
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Running Program

### Prerequisites
- JDK 17 or newer (Maven is included via `mvnw`)

Please run all commands below inside the Lab07/ directory.

### Run the tests
```bash
./mvnw test            # macOS / Linux / Codespaces
.\mvnw.cmd test        # Windows (PowerShell)
```

### Start the quiz
```bash
./mvnw spring-boot:run          # macOS / Linux / Codespaces
.\mvnw.cmd spring-boot:run      # Windows (PowerShell)
```
Open `http://localhost:8080/get-question`. In Codespaces, open the forwarded port 8080 link from the Ports tab and add `/get-question`.

### Troubleshooting
If the build looks stale, run `./mvnw clean install`.

If you see `Permission denied` on `./mvnw` run:
```bash
chmod +x mvnw
```
or run it without the executable bit:
```bash
sh mvnw test
```