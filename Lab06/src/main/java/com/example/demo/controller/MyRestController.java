package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RequestParam;  
import org.springframework.web.bind.annotation.RequestBody;  


@RestController 
public class MyRestController {

  @GetMapping(path="/")
  @ResponseStatus(HttpStatus.OK)
  public String getRoot() {
      return "Good day!";
  }

  // curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/say-hi-back?data=Hi_there
  @PostMapping(path="/say-hi-back", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String say_hi_back(@RequestParam(value = "data", // @RequestBody  @RequestParam
    defaultValue = "Enjoy␣your␣day!\n") String data) {
    return "Echo: " + data;
  }
  
  // curl.exe -G -X POST -H "Content-Type: application/json" --data-urlencode "email=alan@ias.edu" http://localhost:8081/email-address-valid
  // curl.exe -G -X POST -H "Content-Type: application/json" --data-urlencode "email=alan@iasedu" http://localhost:8081/email-address-valid
  // curl.exe -G -X POST -H "Content-Type: application/json" --data-urlencode "email=[EMAIL]" http://localhost:8081/email-address-valid
  @PostMapping(path="/email-address-valid", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String isEmailValid(@RequestParam(value = "email") String email) {
    String data = "";
    ArrayList<String> errors = new ArrayList<>();
    // Email must have a "@"
    if (!email.contains("@")) {
      errors.add("Missing \"@\"!");
    }
    // Email must have a "."
    if (!email.contains(".")) {
      errors.add("Missing \".\"!");
    }
    // Email cannot start with "."
    if (email.startsWith(".")) {
      errors.add("Cannot start with \".\"!");
    }
    // Email cannot end with "."
    if (email.endsWith(".")) {
      errors.add("Cannot end with \".\"!");
    }
    // Email cannot have more than one "." in a row
    if (email.contains("..")) {
      errors.add("Cannot have more than one \".\" in a row!");
    }
    // Email cannot have special characters
    if (email.chars().anyMatch(ch -> !Character.isLetterOrDigit(ch) && ch != ' ' && ch != '@' && ch != '.')) {
      errors.add("Cannot have special characters!");
    }
    // Email cannot have a space
    if (email.contains(" ")) {
      errors.add("Cannot have a space!");
    }
    if (errors.isEmpty()) {
      data = "Email check: " + email + " is valid!\n";
    } else {
      data = "Email check: " + email + " is invalid!\nErrors:\n";
      for (String error : errors) data += error + "\n";
    }
    return data;
  }
  
  // curl.exe -G -X POST -H "Content-Type: application/json" --data-urlencode "password=BestPasswordEver123!" http://localhost:8081/password-quality
  // curl.exe -G -X POST -H "Content-Type: application/json" --data-urlencode "password=TooShort1!" http://localhost:8081/password-quality
  // curl.exe -G -X POST -H "Content-Type: application/json" --data-urlencode "password=[PASSWORD]" http://localhost:8081/password-quality
  @PostMapping(path="/password-quality", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String isPasswordValid(@RequestParam(value = "password") String password) {
    String data = "";
    ArrayList<String> errors = new ArrayList<>();
    // Password must be 12 or more characters
    if (password.length() < 12) {
      errors.add("Too short!");
    }
    // Password must have at least one uppercase letter
    if (!password.chars().anyMatch(Character::isUpperCase)) {
      errors.add("Needs an uppercase letter!");
    }
    // Password must have at least one lowercase letter
    if (!password.chars().anyMatch(Character::isLowerCase)) {
      errors.add("Needs a lowercase letter!");
    }
    // Password must have at least one number
    if (!password.chars().anyMatch(Character::isDigit)) {
      errors.add("Needs a number!");
    }
    // Password must have at least one special character
    if (!password.chars().anyMatch(ch -> !Character.isLetterOrDigit(ch) && ch != ' ')) {
      errors.add("Needs a special character!");
    }
    // Password cannot have a space
    if (password.contains(" ")) {
      errors.add("Cannot have a space!");
    }
    if (errors.isEmpty()) {
      data = "Password check: " + password + " is valid!\n";
    } else {
      data = "Password check: " + password + " is invalid!\nErrors:\n";
      for (String error : errors) data += error + "\n";
    }
    return data;
  }
}
