package com.oracle.oBootJpa02.repository;

import java.util.List;
import com.oracle.oBootJpa02.domain.Member;

public interface MemberRepository {
	Member       memberSave(Member member);
	List<Member> memberFindAll();
	Member       findByMember(Long memberId);
	void         updateByMember(Member member);
	List<Member> findByNames(String searchName);
	List<Member> findByNames(Long id, Long sal);
}
