package com.oracle.oBootDbConnect.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.oracle.oBootDbConnect.domain.Member7;
import com.oracle.oBootDbConnect.repository.MemberRepository;

@Service
public class MemberService {
	private final MemberRepository memberRepository;
	
	public MemberService(MemberRepository memberRepository) {
		this.memberRepository = memberRepository;
	}
	
	//회원가입
	public Long memberSave(Member7 member7) {
		System.out.println("MemberService memberSave Start...");
		Member7 m = memberRepository.save(member7);
		return m.getId();
	}
	
	//회원전체조회
	public List<Member7> memberFindAll() {
		System.out.println("MemberService memberFindAll Start...");
		List<Member7> member7List = memberRepository.findAll();
		System.out.println("MemberService memberFindAll member7List->"+member7List);
		return member7List;
	}

}
