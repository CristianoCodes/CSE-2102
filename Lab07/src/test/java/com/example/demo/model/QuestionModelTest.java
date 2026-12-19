package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.example.demo.model.questions.ArrayQuestionsTrueFalse;
import com.example.demo.model.questions.QuestionTrueFalse;

class QuestionModelTest {

	@Test
	void thereAreFiveQuestions() {
		assertEquals(5, new GetQuestion().getTotalQuestions());
	}

	@Test
	void questionIndexWrapsAround() {
		ArrayQuestionsTrueFalse questions = new ArrayQuestionsTrueFalse();
		assertSame(questions.nextQuestion(0), questions.nextQuestion(5));
	}

	@Test
	void questionStoresTextAndAnswer() {
		QuestionTrueFalse q = new QuestionTrueFalse("Is the sky blue?", true);
		assertEquals("Is the sky blue?", q.getQuestion());
		assertTrue(q.getAnswer());
	}

	@Test
	void newCountStartsAtZero() {
		Count count = new Count();
		assertEquals(0, count.getCount());
		assertEquals(0, count.getAnsweredCorrectly());
	}
}