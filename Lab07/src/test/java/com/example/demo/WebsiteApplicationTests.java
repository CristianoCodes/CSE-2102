package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.example.demo.model.Count;

@SpringBootTest
@AutoConfigureMockMvc
class WebsiteApplicationTests {

	@Autowired
	private MockMvc mvc;

	private MockHttpSession startQuiz() throws Exception {
		MvcResult result = mvc.perform(get("/get-question")).andReturn();
		return (MockHttpSession) result.getRequest().getSession();
	}

	@Test
	void contextLoads() {
	}

	@Test
	void homePageLoads() throws Exception {
		mvc.perform(get("/"))
			.andExpect(status().isOk())
			.andExpect(view().name("home"));
	}

	@Test
	void firstQuestionLoads() throws Exception {
		mvc.perform(get("/get-question"))
			.andExpect(status().isOk())
			.andExpect(view().name("question"));
	}

	@Test
	void answerGivesFeedback() throws Exception {
		MockHttpSession session = startQuiz();
		mvc.perform(post("/get-question").session(session).param("answer", "true"))
			.andExpect(status().isOk())
			.andExpect(model().attribute("isCorrect", false));
	}

	@Test
	void finishingTheQuizRedirectsToFinalAndScores() throws Exception {
		MockHttpSession session = startQuiz();
		for (int i = 0; i < 4; i++) {
			mvc.perform(post("/get-question").session(session).param("answer", "true"))
				.andExpect(status().isOk())
				.andExpect(view().name("question"));
		}
		mvc.perform(post("/get-question").session(session).param("answer", "true"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrlPattern("/final*"));

		Count count = (Count) session.getAttribute("count");
		assertEquals(2, count.getAnsweredCorrectly());
	}

	@Test
	void finalPageShowsTotalQuestions() throws Exception {
		MockHttpSession session = startQuiz();
		mvc.perform(get("/final").session(session))
			.andExpect(status().isOk())
			.andExpect(view().name("final"))
			.andExpect(model().attribute("totalQuestions", 5));
	}
}