package com.oracle.oBootjpa01.repository;
import java.util.List;
import com.oracle.oBootjpa01.domain.Member;

public interface MemberRepository {
	List<Member> findAllMember();
	Member memberSave(Member member);
	List<Member> findByName(String searchName);
	
	
}
