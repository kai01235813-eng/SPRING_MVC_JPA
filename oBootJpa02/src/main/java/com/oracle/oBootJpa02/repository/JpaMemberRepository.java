package com.oracle.oBootJpa02.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.oracle.oBootJpa02.domain.Member;
import com.oracle.oBootJpa02.domain.Team;

import jakarta.persistence.EntityManager;

@Repository
public class JpaMemberRepository implements MemberRepository {

	private final EntityManager em;
	@Autowired
	public JpaMemberRepository(EntityManager em) {
		this.em = em;
	}
	
	@Override
	public Member memberSave(Member member) {
		System.out.println("JpaMemberRepository memberSave member->"+member);
		// 1. 팀 저장 (team이 먼저 저장되어야 함)
		Team team = new Team();
		team.setName(member.getTeamname());
		em.persist(team);
		System.out.println("JpaMemberRepository memberSave team->"+team);
		// 2. 멤버 저장
		member.setTeam(team);
		em.persist(member);
		
		return member;
	}

	@Override
	public List<Member> memberFindAll() {
		List<Member> memberList = em.createQuery("select m from Member m", Member.class)
				                    .getResultList();
		System.out.println("JpaMemberRepository memberFindAll memberList.size()->"+memberList.size());
		return memberList;
	}

	@Override
	public Member findByMember(Long memberId) {
		Member memberFind = em.find(Member.class, memberId);
		System.out.println("JpaMemberRepository findByMember memberFind->"+memberFind);
		return memberFind;
	}

	@Override
	public void updateByMember(Member member) {
		if (member == null || member.getId() == null) {
			throw new IllegalArgumentException("Member or Member ID must not be null");
		}
		int rows = em.createQuery("update Member m set m.name = :name where m.id = :id") // JPQL 객체멤버임. table2컬럼 아님
				     .setParameter("name", member.getName())
				     .setParameter("id", member.getId())
				     .executeUpdate();
		
		System.out.println("JpaMemberRepository updateByMember rows updated->"+rows);
		Member member3 = em.find(Member.class, member.getId());
		System.out.println("JpaMemberRepository updateByMember member3->"+member3);
		System.out.println("JpaMemberRepository updateByMember +member.getTeamname()->"+member.getTeamname());
		
		//Team team = member.getTeam();
		//System.out.println("JpaMemberRepository updateByMember team->"+team);
		
		
		
		em.createQuery("update Team t set t.name = :name where t.team_id = :id")
		  .setParameter("name", member.getTeamname())
		  .setParameter("id", member3.getTeam().getTeam_id())
		  .executeUpdate();
		
		
		
	}

	@Override
	public List<Member> findByNames(String searchName) {
		String pname = "%" + searchName + "%";
		System.out.println("JpaMemberRepository findByNames pname->"+pname);
		List<Member> memberList = em.createQuery("select m from Member m where m.name like :name", Member.class)
									.setParameter("name", pname)
									.getResultList();
		
		System.out.println("JpaMemberRepository findByNames memberList->"+memberList);
		return memberList;
	}

	@Override
	public List<Member> findByNames(Long id, Long sal) {
		List<Member> memberList = em
								.createQuery("select m from Member m where m.id > :id and m.sal > :sal", Member.class)
								.setParameter("id", id)
								.setParameter("sal", sal)
								.getResultList();
		System.out.println("JpaMemberRepository findByNames memberList->"+memberList);
		return memberList;
	}

}
