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
            margin: 5px auto;
            padding: 5px;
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
	        <h2 class="text-center mb-4">게시판 댓글 저장</h2>
	        <!-- 조회 화면이므로 form action은 필요 없음. -->
	        <!-- 만약 수정 페이지로 이동하는 버튼이 있다면, 해당 버튼에 onclick 등으로 처리 -->
			<form action="${pageContext.request.contextPath}/board/replyWrite" method="post">
			    <!-- 게시글 번호 -->
				<div class="row mb-1">
				    <label for="boardNo" class="col-sm-2 col-form-label form-label-col">게시글 번호</label>
				    <div class="col-sm-10">
				        <!-- 게시글 번호는 수정할 수 없도록 readonly 처리 -->
				        <!-- 배경색을 직접 지정해서 회색빛을 더 확실히 줘 봤어! -->
				        <input type="text" class="form-control" id="boardNo" name="board_no" value="${boardDto.board_no}" 
				               readonly="readonly" style="background-color: #e9ecef;">
				    </div>
				</div>		
				
					    
			    <!-- 댓글 제목 -->
			    <div class="row mb-1">
			        <label for="title" class="col-sm-2 col-form-label form-label-col">댓글제목</label>
			        <div class="col-sm-10">
			            <input type="text" class="form-control" id="title" name="title" value="${boardDto.title}">
			        </div>
			    </div>
			
			    <!-- 댓글 내용 -->
			    <div class="row mb-1">
			        <label for="content" class="col-sm-2 col-form-label form-label-col">댓글내용</label>
			        <div class="col-sm-10">
			            <textarea class="form-control" id="content" name="content" rows="5"> </textarea>
			        </div>
			    </div>
			
			    <!-- 작성자 향후 로그인한 사람으로 자동 Setting 되야 함  -->
			    <div class="row mb-1">
			        <label for="empName" class="col-sm-2 col-form-label form-label-col">작성자</label>
			        <div class="col-sm-10">
			            <select name="emp_no" id="emp_no">
							<c:forEach items="${empDtoList}" var="emp">
						        <option value="${emp.emp_no}" <c:if test="${boardDto.emp_no eq emp.emp_no}">selected</c:if>>${emp.emp_name}</option>
						    </c:forEach>
						</select>
			        </div>
			    </div>
			
			    <!-- 조회수 -->
			    <div class="row mb-1">
			        <label for="readCount" class="col-sm-2 col-form-label form-label-col">조회수</label>
			        <div class="col-sm-10">
			            <input type="text" class="form-control" id="readCount" name="read_count" value="${boardDto.read_count}" 
			                   readonly="readonly" style="background-color: #e9ecef;">
			        </div>
			    </div>
			
			    <!-- 참조번호 -->
			    <div class="row mb-1">
			        <label for="ref" class="col-sm-2 col-form-label form-label-col">참조번호</label>
			        <div class="col-sm-10">
			            <input type="text" class="form-control" id="ref" name="ref" value="${boardDto.ref}" 
			                   readonly="readonly" style="background-color: #e9ecef;">
			        </div>
			    </div>
			
			    <!-- 원글 레벨 -->
			    <div class="row mb-1">
			        <label for="reLvl" class="col-sm-2 col-form-label form-label-col">원글 레벨</label>
			        <div class="col-sm-10">
			            <input type="text" class="form-control" id="reLvl" name="re_lvl" value="${boardDto.re_lvl}" 
			                   readonly="readonly" style="background-color: #e9ecef;">
			        </div>
			    </div>
			    
			    <!-- 답글 순서 -->
				<input type="hidden" name="re_step" value="${boardDto.re_step}">
			    
			    <!-- 원글등록일 -->
			    <div class="row mb-1">
			        <label for="inDate" class="col-sm-2 col-form-label form-label-col">원글등록일</label>
			        <div class="col-sm-10">
			            <input type="text" class="form-control" id="inDate" name="in_date" value="${boardDto.in_date}" 
			                   readonly="readonly" style="background-color: #e9ecef;">
			        </div>
			    </div>
    			
			    <!-- 버튼 -->
			    <div class="d-flex gap-2 mt-4 justify-content-center"">
			        <!-- 수정하기 버튼: 폼을 서버로 제출 (type="submit") -->
			        <button type="submit" class="btn btn-primary btn-lg">board 댓글 저장</button>
			        <!-- 목록으로 버튼: 부서 목록 페이지로 이동 (type="button" 유지) -->
			        <button type="button" class="btn btn-secondary btn-lg" onclick="location.href='${pageContext.request.contextPath}/board/list'">목록으로</button>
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