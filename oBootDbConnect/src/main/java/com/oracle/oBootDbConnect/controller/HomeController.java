package com.oracle.oBootDbConnect.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	// 홈 화면 요청
	// 컨트롤러가 정적 파일보다 우선순위가 높음
	@GetMapping("/")
	public String home() {
		System.out.println("HomeController home Start...");
		return "home";
	}
}
