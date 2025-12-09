package com.oracle.oBootJpa02.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@SequenceGenerator
(
		name = "TEAM_SEQ_GEN",           	 // JPA에서 사용할 시퀀스 이름
		sequenceName = "TEAM_SEQ_GENerator", // DB에 생성될 시퀀스 이름
		initialValue = 1, 
		allocationSize = 1
)
@Table(name = "team2")
public class Team {
	@Id
	@GeneratedValue
	(
			strategy = GenerationType.SEQUENCE,
			generator = "TEAM_SEQ_GEN"
	)
	private Long   team_id;
	@Column(name = "teamName",length = 30, nullable = false)
	private String name;
}
