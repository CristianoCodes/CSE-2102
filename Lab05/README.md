# CSE 2102 – Lab 05: REST Publish-Subscribe System

Showing how REST works in conjunction with a publish-subscribe pattern using Python Flask.

## Project Structure

```
Lab05/
├── src/
│   ├── __pycache__/              # git-ignored
│   └── app.py
├── tests/
│   └── test_app.py
├── docs/
│   ├── LabReport.md
│   └── ARCHITECTURE.md
├── .venv/                        # git-ignored
├── .pytest_cache/                # git-ignored
├── .gitignore
├── pytest.ini
├── requirements.txt
└── README.md
```

## Running Program

### Prerequisites
- Python 3.9 or newer

Please run all commands below inside the Lab05/ directory.

### 1. Set up a virtual environment

```bash
python -m venv .venv
```

Activate it:

```bash
# macOS / Linux / Codespaces
source .venv/bin/activate

# Windows (PowerShell)
.venv\Scripts\Activate.ps1
```

### 2. Install dependencies
```bash
pip install -r requirements.txt
```

### 3. Start the server
```bash
python src/app.py
```

The server runs at `http://127.0.0.1:5000`. Leave this terminal open.

### 4. Try the API
Open a second terminal in the project root, activate the virtual environment and install dependencies again (steps 1 and 2), then run:

```bash
# Add subscribers
curl -X POST -H "Content-Type: application/json" -d '{"name":"Ada","URI":"http://ada.site.com"}' http://localhost:5000/add-subscriber

# List subscribers
curl http://localhost:5000/list-subscribers

# Notify everyone of a new subject
curl -X POST -H "Content-Type: application/json" -d '{"subject-update":"Hello world!"}' http://localhost:5000/update-and-notify

# Remove a subscriber
curl -X DELETE -H "Content-Type: application/json" -d '{"name":"Ada"}' http://localhost:5000/delete-subscriber
```

On Windows PowerShell, use curl.exe and escape the quotes, for example:

```powershell
curl.exe -X POST -H "Content-Type: application/json" -d "{\"name\":\"Ada\",\"URI\":\"http://ada.site.com\"}" http://localhost:5000/add-subscriber
```

### 5. Run the tests
```bash
pytest
```