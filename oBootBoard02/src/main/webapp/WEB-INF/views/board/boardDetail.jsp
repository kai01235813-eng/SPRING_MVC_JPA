<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
 <!-- 부트스트랩 CSS CDN 링크 -->
 <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
    <style>
        /* 폼 컨테이너를 페이지 중앙에 배치하고 최대 너비 설정 (선택 사항) */
        .form-container {
            max-width: 70%;
            margin: 2px auto;
            padding: 2px;
            background-color: #FFBB00;
            border: 1px solid #dee2e6;
            border-radius: 8px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body>
	<div id="header">
		<%@ include file="../header.jsp" %>
	</div>
	<div id="contents">
	    <div class="form-container bg-primary bg-opacity-25">
	        <h2 class="text-center mb-4">게시판 상세 조회</h2>
	        <!-- 조회 화면이므로 form action은 필요 없음. -->
	        <!-- 만약 수정 페이지로 이동하는 버튼이 있다면, 해당 버튼에 onclick 등으로 처리 -->
        <form>
		     <!-- 게시글 번호 -->
		    <div class="row mb-1">
		        <label for="boardNo" class="col-sm-2 col-form-label form-label-col">게시글 번호</label>
		        <div class="col-sm-8">
		            <input type="text" class="form-control" id="boardNo" name="board_no" value="${boardDto.board_no}" disabled="disabled">
		        </div>
		    </div>
		    
		    <!-- 제목 -->
		    <div class="row mb-1">
		        <label for="title" class="col-sm-2 col-form-label form-label-col">제목</label>
		        <div class="col-sm-8">
		            <input type="text" class="form-control" id="title" name="title" value="${boardDto.title}" disabled="disabled">
		        </div>
		    </div>
		
		    <!-- 내용 -->
		    <div class="row mb-1">
		        <label for="content" class="col-sm-2 col-form-label form-label-col">내용</label>
		        <div class="col-sm-8">
		            <textarea class="form-control" id="content" name="content" rows="5" disabled="disabled">${boardDto.content}</textarea>
		        </div>
		    </div>
		
		    <!-- 작성자 -->
		    <div class="row mb-1">
		        <label for="empName" class="col-sm-2 col-form-label form-label-col">작성자</label>
		        <div class="col-sm-8">
		            <input type="text" class="form-control" id="empName" name="emp_name" value="${boardDto.emp_name}" disabled="disabled">
		        </div>
		    </div>
		
		    <!-- 조회수 -->
		    <div class="row mb-1">
		        <label for="readCount" class="col-sm-2 col-form-label form-label-col">조회수</label>
		        <div class="col-sm-8">
		            <input type="text" class="form-control" id="readCount" name="read_count" value="${boardDto.read_count}" disabled="disabled">
		        </div>
		    </div>
		
		    <!-- 참조번호 -->
		    <div class="row mb-1">
		        <label for="ref" class="col-sm-2 col-form-label form-label-col">참조번호</label>
		        <div class="col-sm-8">
		            <input type="text" class="form-control" id="ref" name="ref" value="${boardDto.ref}" disabled="disabled">
		        </div>
		    </div>
		
		    <!-- 답글 레벨 -->
		    <div class="row mb-1">
		        <label for="reLvl" class="col-sm-2 col-form-label form-label-col">답글 레벨</label>
		        <div class="col-sm-8">
		            <input type="text" class="form-control" id="reLvl" name="re_lvl" value="${boardDto.re_lvl}" disabled="disabled">
		        </div>
		    </div>
		    <!-- 답글 순서 -->
			<input type="hidden" name="re_step" value="${boardDto.re_step}">
		
		    <!-- 등록일 -->
		    <div class="row mb-1">
		        <label for="inDate" class="col-sm-2 col-form-label form-label-col">등록일</label>
		        <div class="col-sm-8">
		            <input type="text" class="form-control" id="inDate" name="in_date" value="${boardDto.in_date}" disabled="disabled">
		        </div>
		    </div>
    
            <!-- 버튼 -->
			<div class="d-flex gap-2 mt-4 justify-content-center"> <!-- justify-content-center 추가로 버튼들을 가운데 정렬 -->
			    <button type="button" class="btn btn-primary btn-lg" onclick="location.href='${pageContext.request.contextPath}/board/modifyForm?board_no=${boardDto.board_no}'">수정하기</button>
			     <!-- <button type="button" class="btn btn-danger btn-lg" onclick="location.href='${pageContext.request.contextPath}/dept/deleteForm?dept_code=${deptDto.dept_code}'">삭제하기</button> 삭제 버튼은 danger 색상이 어울려! -->
			    <!-- 삭제 버튼: data-bs-toggle과 data-bs-target으로 모달 연결 -->
                <button type="button" class="btn btn-danger btn-lg" data-bs-toggle="modal" data-bs-target="#deleteConfirmModal">삭제하기</button>
    
			    <button type="button" class="btn btn-secondary btn-lg" onclick="location.href='${pageContext.request.contextPath}/board/list'">목록으로</button>
			    <button type="button" class="btn btn-primary btn-lg" onclick="location.href='${pageContext.request.contextPath}/board/replyForm?board_no=${boardDto.board_no}'">댓글쓰기</button>
			</div>
			
			<!-- 삭제 확인 모달 (Modal) -->
			<div class="modal fade" id="deleteConfirmModal" tabindex="-1" aria-labelledby="deleteConfirmModalLabel" aria-hidden="true">
			  <div class="modal-dialog">
			    <div class="modal-content">
			      <div class="modal-header">
			        <!-- 여기 바꿨어! text-center와 fs-3 클래스를 추가했어! -->
			        <h5 class="modal-title text-center fs-3" id="deleteConfirmModalLabel">삭제 확인</h5>
			        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
			      </div>
			      <div class="modal-body">
			        진정 이 board 정보를 삭제하시겠습니까? 삭제된 정보는 되돌릴 수 없습니다.
			      </div>
			      <div class="modal-footer">
			        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">취소</button>
			        <!-- 모달 안의 실제 삭제 버튼 -->
			        <button type="button" class="btn btn-danger" 
			                id="confirmDeleteBtn"  
			                onclick="location.href='${pageContext.request.contextPath}/board/deleteBoard?board_no=${boardDto.board_no}'">
			                삭제
			         </button>
			      </div>
			    </div>
			  </div>
			</div>
        </form>
	    </div>
    </div>
	<div id="footer">
		<%@ include file="../foot.jsp" %>
	</div>
	<!-- 부트스트랩 JS CDN 링크 (<body> 태그 닫기 직전에!) -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>

</body>
</html>