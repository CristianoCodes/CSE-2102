# CSE 2102 – Lab 06: REST Endpoints

Using REST endpoints with a Spring Java system to compute the quality of passwords and have a basic email address validity check, all with unit tests.

## Project Structure

```
Lab06/
├── .mvn/wrapper/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java
│   │   │   └── controller/
│   │   │       └── MyRestController.java
│   │   └── resources/application.properties
│   └── test/java/com/example/demo/
│       └── DemoApplicationTests.java
├── docs/
│   ├── LabReport.md
│   └── ARCHITECTURE.md
├── target/                                  # git-ignored
├── .gitattributes
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Running Program

### Prerequisites
- JDK 25 (Maven is included via `mvnw`)

Please run all commands below inside the Lab06/ directory.

### Run the tests
```bash
./mvnw test            # macOS / Linux / Codespaces
.\mvnw.cmd test        # Windows (PowerShell)
```

### Start the application
```bash
./mvnw spring-boot:run          # macOS / Linux / Codespaces
.\mvnw.cmd spring-boot:run      # Windows (PowerShell)
```
The app runs at `http://localhost:8081`. Leave this terminal open.

### Try the endpoints
In a second terminal (macOS / Linux / Codespaces):

```bash
curl -G -X POST -H "Content-Type: application/json" --data-urlencode 'email=alan@ias.edu' http://localhost:8081/email-address-valid
curl -G -X POST -H "Content-Type: application/json" --data-urlencode 'password=BestPasswordEver123!' http://localhost:8081/password-quality
```

On Windows PowerShell, use curl.exe with double quotes:

```powershell
curl.exe -G -X POST -H "Content-Type: application/json" --data-urlencode "email=alan@ias.edu" http://localhost:8081/email-address-valid
curl.exe -G -X POST -H "Content-Type: application/json" --data-urlencode "password=BestPasswordEver123!" http://localhost:8081/password-quality
```

### Troubleshooting
If you see `Permission denied` on `./mvnw`, run:
```bash
chmod +x mvnw
```
or run it without the executable bit:
```bash
sh mvnw test
```