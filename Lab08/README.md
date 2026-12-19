# CSE 2102 – Lab 08: React quiz with scoring

Again I was provided code and tasked with improving it. Since I originally submitted Lab 08, I added and fixed even more. I refactored the scoring functionality into a controller folder, added a score page, and added testing.

## Project Structure

```
Lab08/
├── docs/
│   ├── LabReport.md                  # Short write-up of what I did
│   └── demo.mp4                      # Demo of the tests and quiz running
├── public/
│   └── robots.txt
├── src/
│   ├── components/
│   │   ├── Quiz.jsx                  # Question list and Done button
│   │   └── Score.jsx                 # Results page
│   ├── controller/
│   │   ├── quizController.js         # Scoring rules
│   │   └── quizController.test.js    # Unit tests for scoring
│   ├── model/
│   │   ├── basic_questions.json      # The 10 quiz questions
│   │   └── basic_questions.test.js   # Unit tests for the question data
│   ├── App.jsx                       # Routes: / (quiz) and /score (results)
│   ├── App.test.jsx                  # Functional tests of the whole app
│   ├── index.css                     # All styling (UConn colors)
│   ├── index.jsx                     # App entry point
│   └── setupTests.js
├── dist/                             # Production build (git-ignored)
├── node_modules/                     # Dependencies (git-ignored)
├── .gitignore
├── index.html
├── package-lock.json
├── package.json                      # Dependencies and npm scripts
├── README.md
└── vite.config.mjs                   # Vite and Vitest configuration
```

## Running Program

### Prerequisites
- Node.js 22.22.2 or newer (24.15+ also works), which includes npm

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