<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
 <!-- 부트스트랩 CSS CDN 링크 -->
 <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
 <!-- 여기에 style 태그 추가 -->
 <style>
    /* 추가적인 스타일 */
    .list-item-row {
        transition: background-color 0.3s ease; /* 배경색 변화를 부드럽게 */
        cursor: pointer; /* 마우스 오버 시 클릭 가능한 것처럼 보이게 */
    }
    
    .list-item-row:hover {
        background-color: #FFC19E !important; /* !important 추가하여 다른 스타일보다 우선 적용 */
    }
    
    /* 목록 헤더와 제목 배경색을 동일하게 설정 */
    .container h2, .row.fw-bold.py-2.border-bottom {
        background-color: #ffc107 !important; /* 경고색(bg-warning)과 동일한 색상 */
        color: #212529; /* 텍스트 색상 */
    }
    
    /* 홀수 번째 시각적 행의 배경색 */
    .data-list-wrapper a:nth-of-type(odd) .list-item-row {
        background-color: #fff3cd; /* 경고색과 어울리는 밝은 배경 */
    }
    
    /* 짝수 번째 시각적 행의 배경색 */
    .data-list-wrapper a:nth-of-type(even) .list-item-row {
        background-color: #ffecb5; /* 경고색과 어울리는 약간 더 진한 배경 */
    }
    
    /* 컨테이너 너비 조정 - 70%로 설정하고 가운데 정렬 */
    .container {
        width: 70% !important;
        margin-left: 15% !important;
        margin-right: 15% !important;
    }
</style>

</head>
<body>
	<div id="header">
		<%@ include file="../header.jsp"%>
	</div>

    <div class="container my-5 bg-warning ">
        <h2 class="text-center mb-4">게시판 조회</h2>

        <!-- 목록 헤더 (레이블) -->
        <div class="row fw-bold py-2 border-bottom bg-secondary text-white">
            <div class="col-5">제목</div>
            <div class="col-3">등록자</div>
            <div class="col-2">조회수</div>
             <div class="col-2">등록일자</div>
            <div class="col-auto ms-auto"></div>
        </div>
        <!-- 데이터 목록 컨테이너 -->
        <!-- 중요: nth-of-type이 제대로 작동하도록 c:forEach를 감싸는 div에 클래스 추가 -->
        <div class="data-list-wrapper ">
            <c:forEach var="boardDto" items="${boardDtoList }" varStatus="status">
  
                <!-- <a> 태그로 전체 row를 감싸는 방식 -->
                <a href="${pageContext.request.contextPath}/board/boardDetail?board_no=${boardDto.board_no}" class="text-decoration-none text-reset">
                    <div class="row py-2 border-bottom list-item-row">
                         <div class="col-5">
                             
	                   	     <c:if test="${boardDto.read_count > 20}">
								    <img src='${pageContext.request.contextPath}/img/hot.gif'>
							 </c:if>
							 <c:if test="${boardDto.re_lvl > 0}">
						       	<img src='${pageContext.request.contextPath}/img/level.gif'  width="${boardDto.re_lvl*10}"> 
					        	<img src='${pageContext.request.contextPath}/img/re.gif'>
						     </c:if>
                        	${boardDto.title }
                         </div>
                        <div class="col-3">${boardDto.emp_name }</div>
                        <div class="col-2">${boardDto.read_count }</div>
                        <div class="col-2">${boardDto.in_date }</div>
                   </div>
                </a>

            </c:forEach>
        </div> <%-- 데이터 목록 컨테이너 끝 --%>
        
        
        <!-- 목록이 비어있을 경우 메시지 -->
        <c:if test="${empty boardDtoList}">
            <div class="row">
                <div class="col text-center py-4 text-muted">등록된 게시판 없습니다.</div>
            </div>
        </c:if>
	</div>

	<!-- 페이징 -->
	<nav aria-label="Page navigation">
		    <ul class="pagination justify-content-center">
		      <c:if test="${page.startPage > page.pageBlock}">
		        <li class="page-item">
		          <a class="page-link" href="/board/list?currentPage=${page.startPage - page.pageBlock}" aria-label="Previous">
		            &laquo; 이전
		          </a>
		        </li>
		      </c:if>
		
		      <c:forEach var="i" begin="${page.startPage}" end="${page.endPage}">
		        <li class="page-item ${i == page.currentPage ? 'active' : ''}">
		          <a class="page-link" href="/board/list?currentPage=${i}">${i}</a>
		        </li>
		      </c:forEach>
		
		      <c:if test="${page.endPage < page.totalPage}">
		        <li class="page-item">
		          <a class="page-link" href="/board/list?currentPage=${page.startPage + page.pageBlock}" aria-label="Next">
		            다음 &raquo;
		          </a>
		        </li>
		      </c:if>
		    </ul>
	 </nav>
	<div id="footer">
		<%@ include file="../foot.jsp" %>
	</div>
    <!-- 부트스트랩 JS CDN 링크 (<body> 태그 닫기 직전에!) -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
</body>
</html>