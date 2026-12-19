export function recordAnswer(answers, questionId, isCorrect) {
  return { ...answers, [questionId]: isCorrect };
}

export function getScore(answers) {
  return Object.values(answers).filter(Boolean).length;
}

export function getCount(answers) {
  return Object.keys(answers).length;
}