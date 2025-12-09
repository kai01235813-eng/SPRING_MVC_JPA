package com.oracle.oBootBoard02.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.oracle.oBootBoard02.dao.EmpDao;
import com.oracle.oBootBoard02.dto.EmpDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmpServiceImpl implements EmpService {
	
	private final EmpDao empDao;

	@Override
	public List<EmpDto> empAllList() {
		System.out.println("EmpServiceImpl empAllList Start...");
		List<EmpDto> empDtoList = empDao.empAllList();
		
		return empDtoList;
	}

}
