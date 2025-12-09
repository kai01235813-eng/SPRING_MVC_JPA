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
            margin: 20px auto;
            padding: 20px;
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
	  	<div class="container form-container  bg-primary bg-opacity-25">
	        <h2 class="text-center mb-4">게시판 등록</h2>
			<form action="${pageContext.request.contextPath}/board/boardWrite" method="post">
			    <!-- 1. 제목 필드: 라벨과 입력칸이 한 줄에! 그리고 다음 줄로 넘어가 -->
			    <div class="row mb-3 align-items-center"> <!-- mb-3으로 아래 여백, align-items-center로 세로 정렬 -->
			        <label for="title" class="col-sm-2 col-form-label text-end">제목 :</label> <!-- 라벨을 위해 컬럼 할당, 텍스트 오른쪽 정렬 -->
			        <div class="col-sm-8">
			            <input type="text" class="form-control" id="title" name="title" placeholder="제목 입력하세요" required>
			        </div>
			    </div>
			
			    <!-- 2. 내용 필드: 라벨과 입력칸이 한 줄에! (내용은 여전히 2줄 높이로) 그리고 다음 줄로 넘어가 -->
			    <div class="row mb-3 align-items-center">
			        <label for="content" class="col-sm-2 col-form-label text-end">내용 :</label>
			        <div class="col-sm-8">
			            <textarea class="form-control" id="content" name="content" rows="5" placeholder="내용 입력하세요" required></textarea>
			        </div>
			    </div>
			    
			    <!-- 3.작성자 향후 로그인한 사람으로 자동 Setting 되야 함  -->
			    <div class="row mb-4">
			        <label for="empName" class="col-sm-2 col-form-label form-label-col">작성자</label>
			        <div class="col-sm-10">
			            <select name="emp_no" id="emp_no">
							<c:forEach items="${empDtoList}" var="emp">
						        <option value="${emp.emp_no}" <c:if test="${boardDto.emp_no eq emp.emp_no}">selected</c:if>>${emp.emp_name}</option>
						    </c:forEach>
						</select>
			        </div>
			    </div>
			
			    <!-- 4. 등록하기 & 초기화 버튼: 한 줄에 나란히, 정중앙 위치 -->
			    <div class="d-flex justify-content-center gap-2">
			        <button type="submit" class="btn btn-primary btn-lg">등록하기</button>
			        <button type="reset" class="btn btn-secondary btn-lg">초기화</button>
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