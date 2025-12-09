package com.oracle.oBootjpaApi01.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.oracle.oBootjpaApi01.domain.Member;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

@Repository // 스프링에서 해당 클래스를 repository bean으로 등록
@RequiredArgsConstructor // final 필드에 대한 생성자 자동 생성
public class JpaMemberRepository implements MemberRepository {
	
	private final EntityManager em; 

	@Override
	public Long save(Member member) {
		System.out.println("JpaMemberRepository save() member->" + member);
		em.persist(member); // JPA를 사용하여 member 엔티티 저장
		System.out.println("JpaMemberRepository save() after persist member->" + member);
		return member.getId(); // 저장된 member의 ID 반환;
	}

	@Override
	public List<Member> findAll() {
		// TODO Auto-generated method stub
		List<Member> listMember = em.createQuery("select m from Member m", Member.class)
									.getResultList();
		System.out.println("JpaMemberRepository findAll listMember.size() -> " + listMember.size());
		return listMember;
	}

	@Override
	public Member findByMember(Long memberId) {
		System.out.println("JpaMemberRepository findByMember() memberId->" + memberId);
		Member member = em.find(Member.class, memberId); 	
		System.out.println("JpaMemberRepository findByMember() member->" + member);
		return member;
	}

	@Override
	public int updateByMember(Member member) {
		int result = 0;
		System.out.println("JpaMemberRepository updateByMember() member->" + member);
		Member member3 = em.find(Member.class, member.getId());
		
		if (member3 != null) { // JPA는 자동으로 변경 감지(Dirty Checking)를 통해 업데이트 수행
			member3.setName(member.getName());
			member3.setSal(member.getSal());
		    result = 1;
		    System.out.println("JpaMemberRepository updateByMember() UPDATE SUCCESS result->" + result);
		    } else {
		    	result = 0;
		    	System.out.println("JpaMemberRepository updateByMember() UPDATE FAIL result->" + result);
		    }
		
		return result;
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteById(Long id) {
		System.out.println("JpaMemberRepository deleteById() id->" + id);
		
		Member member4 = em.find(Member.class, id);
		if (member4 != null) {
			em.remove(member4);
			System.out.println("JpaMemberRepository deleteById() DELETE SUCCESS id->" + id);
		} else {
			System.out.println("JpaMemberRepository deleteById() DELETE FAIL id->" + id);
		}
		
	}

}
