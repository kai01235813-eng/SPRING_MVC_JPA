package com.oracle.oBootBoard02.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
// Main , Login , 비밀번호 찾기
public class MainController {

	@GetMapping("/")
	public String mainPage1() {
		System.out.println("/ mainPage Strart...");
		return "main";
	}	
	@GetMapping("/main")
	public String mainPage3() {
		System.out.println("mainPage Strart...");
		return "main";
	}
}
