package com.example.demo.controller;

import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.MyString;
import com.example.demo.model.GetQuestion;
import com.example.demo.model.Count;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.model.questions.*;

@SessionAttributes("count")

@Controller 
public class HomeController { 

	@GetMapping("/") 
	public String home() { 
		return "home";  // for home.html 
	} 

	@GetMapping({"/get_question", "/get-question"})
	public String questionForm(Model model) {
		Count count = new Count();
		count.count = count.count + 1;
		System.out.println("Count is " + count.getCount());	
		System.out.println("Correct count is " + count.getAnsweredCorrectly());
		model.addAttribute("count", count);
		
		MyString myStringObject = model.containsAttribute("myString") ? (MyString) model.getAttribute("myString") : new MyString();
		GetQuestion getQuestion = new GetQuestion();
		myStringObject.setMyString(getQuestion.nextQuestion(count.getCount()).getQuestion());
		model.addAttribute("myString", myStringObject );

		return "question";
	}

	@PostMapping({"/get_question", "/get-question"})
	public String questionFormPOST(	@ModelAttribute("count") Count count, 
									@ModelAttribute("myString") MyString myStringObject, 
									@RequestParam String answer, 
									Model model) {
		System.out.println("The answer is " + answer);
		
		GetQuestion getQuestion = new GetQuestion();
		QuestionTrueFalse qtf = getQuestion.nextQuestion(count.count);
		model.addAttribute("QuestionTrueFalse", qtf);
		
		System.out.println("Count is " + count.getCount());	
		System.out.println("Correct count is " + count.getAnsweredCorrectly());

		count.count = count.count + 1;
		model.addAttribute("count", count);
		
		myStringObject.setMyString(getQuestion.nextQuestion(count.count).getQuestion());
		model.addAttribute("myString", myStringObject );

		// Compare Boolean values correctly (avoid reference equality)
		Boolean answerBool = Boolean.valueOf(answer);

		// Creates an attribute for whether or not the question was answered correctly
		boolean isCorrect = answerBool.equals(qtf.getAnswer());
		model.addAttribute("isCorrect", isCorrect);
		model.addAttribute("totalQuestions", getQuestion.getTotalQuestions());

		if (isCorrect) {
			System.out.println("Correct!");
			count.answeredCorrectly += 1;
		} else {
			System.out.println("Wrong!");
		}
		
		if (count.count > getQuestion.getTotalQuestions()) {
			return "redirect:/final";
		}
		return "question";
	}

	// New GET handler for final
	@GetMapping("/final")
	public String finalPage(@ModelAttribute("count") Count count, Model model) {
    	GetQuestion getQuestion = new GetQuestion();
    	model.addAttribute("totalQuestions", getQuestion.getTotalQuestions());
    	return "final";
	}
}
