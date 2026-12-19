# CSE 2102 – Lab 04: Basic HTTP with Python Flask

Practicing the HTTP protocol with Python Flask.

## Project Structure

```
Lab04/
├── README.md
├── .gitignore
├── pytest.ini         # Tells pytest where the source code is
├── requirements.txt   # flask, httpx, pytest
├── docs/              # Documentation and media
│   ├── LabReport.md
│   └── demo.mp4
├── src/               # Main source files
│   ├── client.py
│   └── server.py
├── tests/             # pytest tests
│   └── test_server.py
├── .venv/             # git-ignored
└── .pytest_cache/     # git-ignored
```

## Running Program

### Prerequisites
- Python 3.9 or newer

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
python src/server.py
```

The server runs at `http://127.0.0.1:5001`. Leave this terminal open.

### 4. Run the client
Open a second terminal in the project root, activate the virtual environment again (step 1), then run:

```bash
python src/client.py
```

Expected output:

```
Status code: 200
Response text: [1,2,2,3]
Factors: [1, 2, 2, 3]
```

### 5. Try the API directly
```bash
curl "http://127.0.0.1:5001/factors?inINT=12"
```

### 6. Run the tests
```bash
pytest
```