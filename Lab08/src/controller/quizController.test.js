import { recordAnswer, getScore, getCount } from './quizController';

describe('quizController', () => {
  describe('with no answers', () => {
    test('score is 0', () => {
      expect(getScore({})).toBe(0);
    });

    test('count is 0', () => {
      expect(getCount({})).toBe(0);
    });
  });

  describe('recordAnswer', () => {
    test('a correct answer adds 1 to the score and the count', () => {
      const answers = recordAnswer({}, 1, true);
      expect(getScore(answers)).toBe(1);
      expect(getCount(answers)).toBe(1);
    });

    test('a wrong answer adds to the count but not the score', () => {
      const answers = recordAnswer({}, 1, false);
      expect(getScore(answers)).toBe(0);
      expect(getCount(answers)).toBe(1);
    });

    test('answers to different questions add up', () => {
      let answers = recordAnswer({}, 1, true);
      answers = recordAnswer(answers, 2, true);
      answers = recordAnswer(answers, 3, false);
      expect(getScore(answers)).toBe(2);
      expect(getCount(answers)).toBe(3);
    });

    test('changing a correct answer to a wrong one lowers the score', () => {
      let answers = recordAnswer({}, 1, true);
      answers = recordAnswer(answers, 1, false);
      expect(getScore(answers)).toBe(0);
    });

    test('changing a wrong answer to a correct one raises the score', () => {
      let answers = recordAnswer({}, 1, false);
      answers = recordAnswer(answers, 1, true);
      expect(getScore(answers)).toBe(1);
    });

    test('changing an answer does not change the count', () => {
      let answers = recordAnswer({}, 1, true);
      answers = recordAnswer(answers, 1, false);
      expect(getCount(answers)).toBe(1);
    });

    test('recording the same answer twice does not double count', () => {
      let answers = recordAnswer({}, 1, true);
      answers = recordAnswer(answers, 1, true);
      expect(getScore(answers)).toBe(1);
      expect(getCount(answers)).toBe(1);
    });

    test('does not modify the object it was given', () => {
      const original = { 1: true };
      const updated = recordAnswer(original, 2, false);
      expect(original).toEqual({ 1: true });
      expect(updated).not.toBe(original);
    });
  });
});