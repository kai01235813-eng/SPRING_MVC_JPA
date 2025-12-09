package com.oracle.oBootjpa01.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.oracle.oBootjpa01.domain.Member;
import com.oracle.oBootjpa01.service.MemberService;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class MemberController {

		private final MemberService memberService;
		
		public MemberController(MemberService memberService) {
			this.memberService = memberService;
		}
        // 회원 등록 폼
		@GetMapping("/members/new")
		public String createForm() {
			log.info("MemberController createForm Start...");
			return "members/createMemberForm";
		}
		
		@PostMapping("/members/save")
		public String memberSave(Member member1) {
			log.info("MemberController memberSave Start...");
			
			Long id = memberService.memberSave(member1);
			return "redirect:/";
		}
		
		@GetMapping("/members")
		public String listMember(Model model) {
            log.info("MemberController listMember Start...");
            List<Member> memberList = memberService.getListMember();
            System.out.println("MemberController listMember memberList.size()->"+memberList.size());
            model.addAttribute("members", memberList);
            return "members/memberList";
        }
		
		@GetMapping("/members/search")
		public String membersSearch(Member member1, Model model) {
			log.info("MemberController membersSearch Start...");
			System.out.println("MemberController membersSearch member1->"+member1);
			List<Member> memberList = memberService.getListSearchMember(member1.getName());
			System.out.println("MemberController membersSearch Start...->"+member1);
			model.addAttribute("members", memberList);
			
			return "members/memberList";
		}
		
		
		
}
