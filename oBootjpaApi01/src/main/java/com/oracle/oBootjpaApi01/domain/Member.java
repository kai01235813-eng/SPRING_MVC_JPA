package com.oracle.oBootjpaApi01.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "member5") // 실제로 객체가 있을 테이블명 매핑
@SequenceGenerator(         //시퀀스 생성기 설정
		name = "member_seq_gen5",  // JPA에서 사용할 시퀀스 이름	
		sequenceName = "member5_seq_generator5", // DB에 생성한 시퀀스 이름, ORM중 Relational, Mapping
		initialValue = 1, 
		allocationSize = 1
		)
public class Member {
	
	@Id // id를 primary key로 지정
	@GeneratedValue( // id 자동생성 설정
					strategy = GenerationType.SEQUENCE, // 시퀀스 전략 사용
					generator = "member_seq_gen5" // 위에서 정의한 시퀀스 이름 지정, ORM중 O bject
			        )
	private Long id;
	
	@Column(name = "userName", length = 50, nullable = false) // DB 컬럼명과 매핑 , ORM중 Relational, Mapping
	private String name;  // ORM중 O bject
	
	private String sal;
	
	@ManyToOne // 다대일 단방향 설정
	@JoinColumn(name = "team_id") // 외래키 매핑
	private Team team;
}
