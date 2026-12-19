# CSE 2102 – Lab 08: React Quiz With Scoring

Again I was provided code and tasked with improving it. Since I originally submitted Lab 08, I added and fixed even more. I refactored the scoring functionality into a controller folder, added a score page, and added testing.

## Project Structure

```
Lab08/
├── public/
│   └── robots.txt
├── src/
│   ├── components/
│   │   ├── Quiz.jsx
│   │   └── Score.jsx
│   ├── controller/
│   │   ├── quizController.js
│   │   └── quizController.test.js
│   ├── model/
│   │   ├── basic_questions.json
│   │   └── basic_questions.test.js
│   ├── App.jsx
│   ├── App.test.jsx
│   ├── index.css
│   ├── index.jsx
│   └── setupTests.js
├── docs/
│   ├── LabReport.md
│   └── ARCHITECTURE.md
├── dist/                        # git-ignored
├── node_modules/                # git-ignored
├── .gitignore
├── index.html
├── package-lock.json
├── package.json
├── README.md
└── vite.config.mjs
```

## Running Program

### Prerequisites
- Node.js 20.19+ or 22.12+ (includes npm)

Please run all commands below inside the Lab08/ directory.

### 1. Install dependencies
```bash
npm install
```

### 2. Run the tests
```bash
npm test
```

### 3. Start the quiz
```bash
npm start
```
Open `http://localhost:3000`. In Codespaces, open the forwarded port 3000 link from the Ports tab. Leave this terminal open while you use the app.

### 4. Build for production (optional)
```bash
npm run build
```
The output goes to `dist/`.