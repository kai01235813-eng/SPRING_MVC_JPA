package com.oracle.oBootjpa01.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.oracle.oBootjpa01.domain.Member;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class JpaMemberRepository implements MemberRepository {
	
	// JPA DML - EntityManager 필수(***), mybatis sqlSessionTemplate 과 유사
	private final EntityManager em;
//	@Autowired -> @RequiredArgsConstructor 로 대체
//	public JpaMemberRepository(EntityManager em) {
//		this.em = em;
//	}
	
	@Override
	public List<Member> findAllMember() {
		List<Member> memberList = em.createQuery("select m from Member m", Member.class)
									.getResultList();
		System.out.println("JpaMemberRepository findAllMember memberList.size()->"+memberList.size());
		return memberList;
	}

	@Override
	public Member memberSave(Member member) {
		System.out.println("JpaMemberRepository memberSave Start...");
		em.persist(member); // JPA 등록
		// TODO Auto-generated method stub
		return member;
	}

	@Override
	public List<Member> findByName(String searchName) {
		String pname = "%" + searchName + "%";
		System.out.println("JpaMemberRepository findByName pname->"+pname);
		List<Member> memberList = em.createQuery("select m from Member m where m.name like :pname", Member.class)
									.setParameter("pname", pname)
									.getResultList();
		// TODO Auto-generated method stub
		System.out.println("JpaMemberRepository findByName memberList.size()->"+memberList.size());
		return memberList;
	}

}
