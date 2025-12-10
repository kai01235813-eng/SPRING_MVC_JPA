package com.oracle.oBootDbConnect.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.oracle.oBootDbConnect.domain.Member7;

// @Repository
public class MemoryMemberRepository implements MemberRepository {
	
	private static Map<Long, Member7> store = new HashMap<Long, Member7>();
	private static Long sequence = 0L;

	@Override
	public Member7 save(Member7 member7) {
		member7.setId(++sequence);
		store.put(member7.getId(), member7);
		System.out.println("MemoryMemberRepository save member7->"+member7);
		return member7;
	}

	@Override
	public List<Member7> findAll() {
		System.out.println("MemoryMemberRepository findAll->");
		List<Member7> member7List = store.values()
										 .stream()
										 .toList();
		System.out.println("MemoryMemberRepository findAll member7List->"+member7List);
		
		return member7List;
	}

}
