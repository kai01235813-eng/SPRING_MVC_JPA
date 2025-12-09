package com.oracle.oBootjpaApi01.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.oracle.oBootjpaApi01.domain.Member;
import com.oracle.oBootjpaApi01.repository.MemberRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service // service bean으로 등록
@Transactional // 트랜잭션 설정
@RequiredArgsConstructor // final 필드에 대한 생성자 자동 생성
public class MemberService {
	private final MemberRepository memberRepository; // service와 repository(dao) 연결
													// RequiredArgsConstructor로 final 필드 자동 주입

	public List<Member> getListAllMember() {
		List<Member> listMember = memberRepository.findAll();
		System.out.println("MemberService getListAllMembe1() listMember.size()->" + listMember.size());
		return listMember;
	}

	public Long saveMember(@Valid Member member1) {
		System.out.println("MemberService saveMember() member1->" + member1);
		Long id = memberRepository.save(member1);
		System.out.println("MemberService saveMember() id->" + id);
		// TODO Auto-generated method stub
		return id;
	}

	public Member findByMember(Long memberId) {
		System.out.println("MemberService findByMember() memberId->" + memberId);
		Member member = memberRepository.findByMember(memberId);
		System.out.println("MemberService findByMember() member->" + member);
		
		return member;
	}

	public void updateMember(Long id, String name, String sal) {
		Member member = new Member();
		member.setId(id);
		member.setName(name);
		member.setSal(sal);
		System.out.println("MemberService updateMember() member->" + member);
		memberRepository.updateByMember(member);
		
		return;
		
	}

	public void deleteMember(Long id) {
		Member member = new Member();
		member.setId(id);
		System.out.println("MemberService deleteMember() id->" + id);
		memberRepository.deleteById(id);
		
		return;
		
		
		// TODO Auto-generated method stub
		
	}

	
}
