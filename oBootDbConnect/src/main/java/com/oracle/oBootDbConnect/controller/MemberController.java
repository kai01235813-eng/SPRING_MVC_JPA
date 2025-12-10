package com.oracle.oBootDbConnect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.oracle.oBootDbConnect.domain.Member7;
import com.oracle.oBootDbConnect.service.MemberService;

@Controller
public class MemberController {
	
	private final MemberService memberService;
	  //    객체 의존관계를 외부에서 넣어주는 것을 DI (Dependency Injection), 의존성 주입이라 함
	  //    이전 에서는 개발자가 직접 주입했고, 여기서는 @Autowired에 의해 스프링이 주입

	  //    @Component 를 포함하는 다음 애노테이션도 스프링 빈으로 자동 등록된다.
	  //    @Controller
	  //    @Service
	  //    @Repository

	  //    스프링 빈을 등록하는 2가지 방법
	  //    컴포넌트 스캔과 자동 의존관계 설정
	  //    자바 코드로 직접 스프링 빈 등록하기

	
	@Autowired
	public MemberController(MemberService memberService) {
		this.memberService = memberService;
	}

	@GetMapping("/members/memberForm")
	public String memberForm() {
		System.out.println("MemberController memberForm Start...");
		return "members/createMemberForm";
	}
	
	@PostMapping("/members/newSave")
	public String memberSave(Member7 member7) {
		System.out.println("MemberController memberSave Start...");
		Long id = memberService.memberSave(member7);
		System.out.println("MemberController memberSave id->"+id);
		return "redirect:/";
	}
	
	@GetMapping("/members/memberList")
	public String memberFindAll(Model model) {
		System.out.println("MemberController memberFindAll Start...");
		List<Member7> memberList = memberService.memberFindAll();
		model.addAttribute("members", memberList);
		return "members/memberList";
	}
	
}
