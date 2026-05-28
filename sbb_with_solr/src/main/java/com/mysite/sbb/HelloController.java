package com.mysite.sbb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {
	@GetMapping("/sbb")
	@ResponseBody
	public String hello() {
		return "sbb월드에 오신 걸 환영합니다.";
	}
}
