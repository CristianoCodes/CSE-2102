import questions from './basic_questions.json';

describe('basic_questions model', () => {
  test('contains 10 questions', () => {
    expect(questions).toHaveLength(10);
  });

  test('every question has a unique id', () => {
    const ids = questions.map((q) => q.id);
    expect(new Set(ids).size).toBe(questions.length);
  });

  test('every question has text', () => {
    questions.forEach((q) => {
      expect(typeof q.question).toBe('string');
      expect(q.question.trim().length).toBeGreaterThan(0);
    });
  });

  test('every question has 4 answers with unique answer-ids', () => {
    questions.forEach((q) => {
      expect(q.answers).toHaveLength(4);
      const answerIds = q.answers.map((a) => a['answer-id']);
      expect(new Set(answerIds).size).toBe(4);
    });
  });

  test('every question has exactly one correct answer', () => {
    questions.forEach((q) => {
      const correct = q.answers.filter((a) => a.isCorrect === true);
      expect(correct).toHaveLength(1);
    });
  });

  test('every answer has text and a boolean isCorrect', () => {
    questions.forEach((q) => {
      q.answers.forEach((a) => {
        expect(a.answer.trim().length).toBeGreaterThan(0);
        expect(typeof a.isCorrect).toBe('boolean');
      });
    });
  });
});