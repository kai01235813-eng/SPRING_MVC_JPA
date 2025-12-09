package com.oracle.oBootJpa02.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.oracle.oBootJpa02.domain.Member;
import com.oracle.oBootJpa02.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class MemberService {
	private final MemberRepository memberRepository; // DI : dependency injection 만들게됨
	
	public List<Member> getListAllMember() {
		List<Member> memberList = memberRepository.memberFindAll();
		System.out.println("MemberService memberFindAll memberList.size()->"+memberList.size());
		System.out.println("MemberService memberFindAll memberList->"+memberList);
		return memberList;
	}
	
	public Member memberSave(Member member) {
		System.out.println("MemberService memberSave member1->"+member);
		memberRepository.memberSave(member);
		System.out.println("MemberService memberSave member2->"+member);
		
		
		
		return	member;
	}

	public Member findByMember(Long memberId) {
		Member memberFind = memberRepository.findByMember(memberId);
		System.out.println("MemberService findByMember memberFind->"+memberFind);
		return memberFind;
	}

	public void memberUpdate(Member member) {
		System.out.println("MemberService memberUpdate member->"+member);
		memberRepository.updateByMember(member);
		
	}

	public List<Member> getListSearchMember(String searchName) {
		System.out.println("MemberService getListSearchMember searchName->"+searchName);
		List<Member> memberList = memberRepository.findByNames(searchName);
		System.out.println("MemberService getListSearchMember memberList->"+memberList);
		return memberList;
	}

	public List<Member> getListFindByMembers(Member member) {
		System.out.println("MemberService getListFindByMembers member->"+member);
		List<Member> memberList = memberRepository.findByNames(member.getId(), member.getSal());
		// TODO Auto-generated method stub
		return memberList;
	}

}
