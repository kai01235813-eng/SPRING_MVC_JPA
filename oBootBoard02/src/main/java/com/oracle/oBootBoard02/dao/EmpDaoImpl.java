package com.oracle.oBootBoard02.dao;

import java.util.List;
import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Repository;
import com.oracle.oBootBoard02.dto.EmpDto;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class EmpDaoImpl implements EmpDao {

	private final SqlSession session;
	
	@Override
	public List<EmpDto> empAllList() {
		System.out.println("EmpDaoImpl empAllList Start...");
		List<EmpDto> empDtoList =  null;
		
		try {
			// Map ID tkEmpAllList
			empDtoList = session.selectList("tkEmpAllList");
			System.out.println("EmpDaoImpl empAllList empDtoList->" + empDtoList);
		} catch (Exception e) {
			System.out.println("EmpDaoImpl empAllList e.getMessage()->" + e.getMessage());
		}
		
		
		return empDtoList;
	}

}
