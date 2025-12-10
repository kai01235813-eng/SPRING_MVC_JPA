package com.oracle.oBootDbConnect.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.oracle.oBootDbConnect.repository.JdbcMemberRepository;
import com.oracle.oBootDbConnect.repository.MemberRepository;

@Configuration
public class SpringConfig {
	
	private DataSource dataSource;
	
	SpringConfig(DataSource dataSource) {
        this.dataSource = dataSource;
    }
	
	@Bean
	public MemberRepository memberRepository() {
        // return new MemoryMemberRepository();
        return new JdbcMemberRepository(dataSource);
    }

}
