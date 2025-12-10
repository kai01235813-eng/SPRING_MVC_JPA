package com.oracle.oBootjpaApi01.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.oracle.oBootjpaApi01.domain.Member;
import com.oracle.oBootjpaApi01.dto.Dept;
import com.oracle.oBootjpaApi01.service.MemberService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;

//@Controller 		// 스프링 MVC 컨트롤러임을 명시
//@ResponseBody // REST API 컨트롤러임을 명시
@RestController  // @Controller + @ResponseBody 역할. Rest API 컨트롤러임을 명시
@RequiredArgsConstructor 	// final 필드에 대한 생성자 자동 생성
@Slf4j             // 로깅을 위한 SLF4J 어노테이션

public class JpaRestApiController { 	
	private final MemberService memberService; 		
	
	@RequestMapping("/helloTest")
	public String helloTest() {
		System.out.println("JpaRestApiController helloTest() START ");
		String hello = "Hello JPA REST API World!";
		log.info("JpaRestApiController helloTest() hello->", hello);
		
		return hello;
	}
	
	@GetMapping("/rtnDept")
	public Dept rtnDept(Dept dept3) {
		Dept d = new Dept();
		d.setDeptno(dept3.getDeptno());
		d.setDname = "ACCOUNTING";
		d.setLoc("NEW YORK");
		System.out.println("JpaRestApiController rtnDept() d->"+d);
		return d;
	}
	
	
	// Bad Api. security 이슈 발생 가능
	
	@GetMapping("/restApi/v1/members")
	public List<Member> memberVer1() {
		System.out.println("JpaRestApiController memberVer1() START ");
		List<Member> listMember = memberService.getListAllMember();
		System.out.println("JpaRestApiController memberVer1() listMember.size()->"+listMember);
		return listMember;
	}
	
	
	// Good Api. 보안 이슈 해결용
	
	@GetMapping("/restApi/v21/members") 	
	public Result memberVer21() {
		System.out.println("JpaRestApiController memberVer21() START ");
		List<Member> listMember = memberService.getListAllMember();
		System.out.println("JpaRestApiController memberVer21() listMember.size()->" + listMember);
		List<MemberRtnDto> resultList = new ArrayList<MemberRtnDto>();
		// 보안 처리	 --> 필요 Data만 전송
		for (Member m : listMember) { // 자바 기본의 collection 처리부분을 참고. for문의 향상된 버전
            MemberRtnDto memberRtnDto = new MemberRtnDto(m.getName(), m.getSal());
            System.out.println("JpaRestApiController memberVer21() memberRtnDto -> " + memberRtnDto);
            resultList.add(memberRtnDto); 
        }
		System.out.println("JpaRestApiController memberVer21()->" + resultList);
		
		return new Result(resultList.size(), resultList); 		// Result 클래스 사용
	}
	
	
	// API 저장
	@PostMapping("/restApi/v2/memberSave")
	public CreateMemberResponse saveMemberV1(@RequestBody @Valid CreateMemberRequest cmember1) {
		System.out.println("JpaRestApiController saveMemberV1() member1->" + cmember1);
		Member member1 = new Member();
		member1.setName(cmember1.getName());
		member1.setSal(cmember1.getSal());
		
		Long id = memberService.saveMember(member1);
		return new CreateMemberResponse(id);
	}
	
	@GetMapping("/restApi/v15/members/{id}")
	public Member membersV15(@PathVariable("id") Long id) {
		System.out.println("JpaRestApiController membersV15() id->" + id);
		Member findMember = memberService.findByMember(id);
		System.out.println("JpaRestApiController membersV15() findMember->" + findMember);
		return findMember;
	
	}
	
	@PutMapping("/restApi/v21/members/{id}") // update API. 업데이트는 put 매핑 사용
	public UpdateMemberResponse updateMemberV21(@PathVariable("id") Long id,
			@RequestBody @Valid UpdateMemberRequest uMember) {

		System.out.println("JpaRestApiController updateMemberV21() id->" + id);
		System.out.println("JpaRestApiController updateMemberV21() uMember->" + uMember);
		memberService.updateMember(id, uMember.getName(), uMember.getSal());
		
		Member findMember = memberService.findByMember(id);
		System.out.println("JpaRestApiController updateMemberV21() findMember->" + findMember);
		return new UpdateMemberResponse(findMember.getId(), findMember.getName(), findMember.getSal());
		
	}
	
	@DeleteMapping("/restApi/v21/deleteMembers/{id}") // delete API. 삭제는 delete 매핑 사용
	public CreateMemberResponse deleteMemberV21(
		@PathVariable("id") Long id
		) {
		System.out.println("JpaRestApiController deleteMemberV21() id->" + id);
		memberService.deleteMember(id);
		// repository --> deleteById(id);
		return new CreateMemberResponse(id);

	}
	
	
	
	@Data // 컨트롤러 내부 클래스. 컨트롤러에서만 사용하니까 내부 클래스로 작성. 유지보수가 더 편함
	static class UpdateMemberRequest {
		private String name;
		private String sal;
	}
	
	@Data
	@AllArgsConstructor
	class UpdateMemberResponse {
		private Long id;
		private String name;
		private String sal;

	}
	
	

		
	@Data // 컨트롤러 내부 클래스. 컨트롤러에서만 사용하니까 내부 클래스로 작성. 유지보수가 더 편함
			// static은 공유클래스이므로 @allargsconstructor 사용 불가
	static class CreateMemberRequest {
		@NotEmpty // name 필드가 비어있지 않도록 검증
		private String name;
		private String sal;
	
			
		}
	
		
	
	
	@Data // 컨트롤러 내부 클래스. 컨트롤러에서만 사용하니까 내부 클래스로 작성. 유지보수가 더 편함
	@RequiredArgsConstructor
	class CreateMemberResponse {
		private final Long id;

	
	}
	
	
	@Data
	@RequiredArgsConstructor
	class Result<T> {
		private final int totcount;
		private final T data;
	
		}
	
	
	
	// Good Api. 람다 사용 버전. 목표 : 이름, 급여만 노출
		@GetMapping("/restApi/v22/members") 	
		public Result memberVer22() {
			List<Member> listMember = memberService.getListAllMember();
			List<MemberRtnDto> memberCollect = 
					listMember.stream()
									.map(m -> new MemberRtnDto(m.getName(), m.getSal())) // 화살표가 람다식
									.toList();
			
			System.out.println("JpaRestApiController memberVer22() memberCollect->" + memberCollect);
			
			return new Result(memberCollect.size(), memberCollect); 		// Result 클래스 사용
		}
	

	// API 유출 dto
	@Data
	@AllArgsConstructor
    private class MemberRtnDto { // 내부 클래스. 외부에서는 사용하지 못함. 컨트롤러 내부에서만 사용
        private String name;
        private String sal;
        }

        // Getters and setters (if needed)
    }


