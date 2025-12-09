package com.oracle.oBootJpa02.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;

@Entity
@Data
@SequenceGenerator(
		name = "MEMBER_SEQ_GEN",              // JPA에서 사용할 시퀀스 이름
		sequenceName = "MEMBER_SEQ_GENerator", // DB에 생성될 시퀀스 이름
		initialValue = 1, 
		allocationSize = 1
		)
@Table(name = "member2")
public class Member {
	@Id
	@GeneratedValue(
			strategy = GenerationType.SEQUENCE, 
			generator = "MEMBER_SEQ_GEN"
			)
	@Column(name = "member_id")
	private Long   id;
	@Column(name = "userName", length = 50 , nullable = true)
	private String name;
	private Long   sal;
	
	// 관계설정
	@ManyToOne
	@JoinColumn(name = "team_id")
	private Team team;
	
	@Transient // DB컬럼 아님
	private String teamname;
	@Transient
	private Long teamId;

}
