package com.mysite.sbb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mysite.sbb.question.QuestionService;

//@RequiredArgsConstructor
@Controller
public class TestController {

//	private final QuestionService questionService;
	
	@GetMapping("/test/list")
	public String list() {
		return "question_list"; 
		
	}
}
