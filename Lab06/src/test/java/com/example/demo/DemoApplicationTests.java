package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.controller.MyRestController;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void validEmailTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isEmailValid("alan@ias.edu");
    	assertTrue(result.contains("is valid!"));
	}

	@Test
	void missingAtEmailTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isEmailValid("alan.ias.edu");
    	assertTrue(result.contains("Missing \"@\"!"));
	}

	@Test
	void missingPeriodEmailTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isEmailValid("alan@iasedu");
    	assertTrue(result.contains("Missing \".\"!"));
	}

	@Test
	void startPeriodEmailTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isEmailValid(".alan@ias.edu");
    	assertTrue(result.contains("Cannot start with \".\"!"));
	}

	@Test
	void endPeriodEmailTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isEmailValid("alan@ias.edu.");
    	assertTrue(result.contains("Cannot end with \".\"!"));
	}

	@Test
	void consecutivePeriodEmailTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isEmailValid("alan@ias..edu");
    	assertTrue(result.contains("Cannot have more than one \".\" in a row!"));
	}

	@Test
	void specialCharacterEmailTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isEmailValid("ala!n@ias.edu");
    	assertTrue(result.contains("Cannot have special characters!"));
	}

	@Test
	void spaceEmailTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isEmailValid("alan smith@ias.edu");
    	assertTrue(result.contains("Cannot have a space!"));
	}

	@Test
	void validPasswordTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isPasswordValid("BestPasswordEver123!");
    	assertTrue(result.contains("is valid!"));
	}

	@Test
	void tooShortPasswordTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isPasswordValid("TooShort1!");
    	assertTrue(result.contains("Too short!"));
	}

	@Test
	void uppercasePasswordTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isPasswordValid("needsuppercase1!");
    	assertTrue(result.contains("Needs an uppercase letter!"));
	}

	@Test
	void lowercasePasswordTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isPasswordValid("NEEDSLOWERCASE1!");
    	assertTrue(result.contains("Needs a lowercase letter!"));
	}

	@Test
	void numberPasswordTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isPasswordValid("NeedsANumber!");
    	assertTrue(result.contains("Needs a number!"));
	}

	@Test
	void specialPasswordTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isPasswordValid("NeedsASpecialCharacter1");
    	assertTrue(result.contains("Needs a special character!"));
	}

	@Test
	void spacePasswordTest() {
    	MyRestController controller = new MyRestController();
    	String result = controller.isPasswordValid("CannotHaveA Space1!");
    	assertTrue(result.contains("Cannot have a space!"));
	}
}