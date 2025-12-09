package com.oracle.oBootjpaApi01.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "team5")
@SequenceGenerator( // 시퀀스 생성기 설정
					name = "team_seq_gen5", // JPA에서 사용할 시퀀스 이름
					sequenceName = "team5_seq_generator", // DB에 생성한 시퀀스 이름
					initialValue = 1, allocationSize = 1)
public class Team {
	
	@Id // id를 primary key로 지정
    @jakarta.persistence.GeneratedValue( // id 자동생성 설정
            strategy = jakarta.persistence.GenerationType.SEQUENCE, // 시퀀스 전략 사용
            generator = "team_seq_gen5" // 위에서 정의한 시퀀스 이름 지정"
            )
	private Long teamId;
	
	@jakarta.persistence.Column(name = "teamName", length = 50, nullable = false) // DB 컬럼명과 매핑
	private String Name;
}
