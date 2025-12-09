package com.oracle.oBootJpa02.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.oracle.oBootJpa02.domain.Member;
import com.oracle.oBootJpa02.service.MemberService;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class MemberController {
	private final MemberService memberService;
	
	public MemberController(MemberService memberService) { // 이렇게해도 되고 @RequiredArgsConstructor로도 가능
		this.memberService = memberService;
	}
	
	@GetMapping("/members/new")
	public String createMemberForm() {
		log.info("MemberController createMemberForm() start...");
		return "members/createMemberForm";
	}
	
	@PostMapping("/memberSave")
	public String	memberSave(Member member) {
        log.info("MemberController memberSave start...");
        memberService.memberSave(member);
        return "redirect:/";
    }
	
	@GetMapping("/members")
	public String memberList(Model model) {
		log.info("MemberController memberList() start...");
		List<Member> memberList = memberService.getListAllMember();
		System.out.println("MemberController memberList memberList->"+memberList);
		model.addAttribute("memberList", memberList);
		
		return "members/memberList";
	}
	
	@GetMapping("/memberModifyForm")
	public String memberModify(Member member, Model model) {
		log.info("MemberController memberModify start...");
		System.out.println("MemberController memberModify member->"+member);
		
		Member memberFind = memberService.findByMember(member.getId());
		System.out.println("MemberController memberModify memberFind->"+memberFind);
		model.addAttribute("member", memberFind);
		return "members/memberModify";
	}
	
	@PostMapping("/memberUpdate")
	public String memberUpdate(Member member) {
		log.info("MemberController memberUpdate start...");
		System.out.println("MemberController memberUpdate member->" + member);
		memberService.memberUpdate(member);
		return "redirect:/members";
	}
	
	@GetMapping("/members/search")
	public String search(Member member, Model model) {
		log.info("MemberController search() start...");
		System.out.println("MemberController search member->" + member);
		List<Member> memberList = memberService.getListSearchMember(member.getName());
		model.addAttribute("memberList", memberList);
		return "members/memberList";
	}
	
	///findByListMembers
	@GetMapping("/members/findByListMembers")
	public String findByListMembers(Member member, Model model) {
		log.info("MemberController findByListMembers() start...");
		System.out.println("MemberController findByListMembers member->" + member);
		List<Member> memberList = memberService.getListFindByMembers(member);
		
		System.out.println("MemberController findByListMembers memberList->" + memberList);
		
		model.addAttribute("memberList", memberList);
		return "members/memberList";
	}
	
}
