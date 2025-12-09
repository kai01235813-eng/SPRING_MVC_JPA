package com.oracle.oBootHello.controller;


import org.slf4j.Logger; //
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.service.annotation.GetExchange;

import com.oracle.oBootHello.dto.Emp;

@Controller
public class HelloController {
	private static final Logger LOGGER = LoggerFactory.getLogger(HelloController.class);
	
	@RequestMapping("hello")
	public String hello(Model model) {
		System.out.println("HelloController hello ");
		LOGGER.info("start logger");
		
		
		// View level --> templates/hello.html
		// ViewResolver --> Prefix(templates/) + return(hello) + suffix(.html)
		return "hello";
	}

	
	@ResponseBody
	@GetMapping("ajaxEmp")
	public Emp ajaxEmp(
				@RequestParam("empno") String empno,
				@RequestParam("ename") String ename
			) {
		System.out.println("ajaxEmp Start...");
		System.out.println("ajaxEmp Start->"+empno);

		Emp emp = new Emp();
		emp.setEmpno(empno);
		emp.setEname(ename);
		
		System.out.println("ajaxEmp emp->"+emp);
		
		return emp;
	}
	
		
}
