package com.oracle.oBootjpa01.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.oracle.oBootjpa01.domain.Member;
import com.oracle.oBootjpa01.repository.MemberRepository;

@Service
@Transactional // JPA 트랜잭션 처리. 서비스에 걸어주는 것이 좋음. 커밋 or 롤백처리
public class MemberService {
	// DI -- MemberRepository 연동
	private final MemberRepository memberRepository;
	
	public MemberService(MemberRepository memberRepository) {
		this.memberRepository = memberRepository;
	}
	
	// 회원 가입
	public Long memberSave(Member member) {
		Member member1 = memberRepository.memberSave(member);
		System.out.println("MemberService memberSave member1.getId()->"+member1.getId());
		return member1.getId();
	}
	
	public List<Member> getListMember() {
		List<Member> memberList = memberRepository.findAllMember();
		System.out.println("MemberService getListMember memberList.size()->"+memberList.size());
		return memberList;
	}

	public List<Member> getListSearchMember(String searchName) {
		System.out.println("MemberService getListSearchMember Start...");
		List<Member> memberList = memberRepository.findByName(searchName);
		System.out.println("MemberService getListMember memberList.size()->"+memberList.size());
		return memberList;
	}
}
