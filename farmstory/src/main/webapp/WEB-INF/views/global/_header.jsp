<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<header>
	<!-- 로고 -->
	<a href="${pageContext.request.contextPath}/main/main.do" class="logo"><img src="${pageContext.request.contextPath}/images/logo.png"
		alt="메인로고"></a>
	<!-- 오른쪽 상단 메뉴 -->
	<div>
		<a href="${pageContext.request.contextPath}/main/main.do">HOME</a> | 
		<c:choose>
			<c:when test="${empty sessionScope.sessUser}">
				<a href="${pageContext.request.contextPath}/user/login.do">로그인</a> | 
				<a href="${pageContext.request.contextPath}/user/terms.do">회원가입</a> |
			</c:when>
			<c:otherwise>
				<form action="${pageContext.request.contextPath}/user/logout.do" method="post">
					<button type="submit">로그아웃</button> |
				</form>
				<c:if test="${sessionScope.sessUser.role eq 'ADMIN'}">
					<a href="${pageContext.request.contextPath}/admin/dashboard.do">관리자</a> |
				</c:if>
			</c:otherwise>
		</c:choose>
		<a href="#">고객센터</a>
	</div>
	<!-- 오른쪽 테스트 배너 -->
	<img class="text" src="${pageContext.request.contextPath}/images/head_txt_img.png"
		alt="3만원이상 무료배송">
	<!-- 메인 메뉴(GNB) -->
	<ul class="gnb">
		<li><a href="${pageContext.request.contextPath}/intro/greeting/greeting.do?menu=Introduction&category=GREETING">팜스토리소개</a></li>
		<li><a href="${pageContext.request.contextPath}/market/product-list/product-list.do?menu=Cart&category=CART">장보기</a></li>
		<li><a href="${pageContext.request.contextPath}/post/list.do?menu=CropsStory&category=CROPS_STORY">농작물이야기</a></li>
		<li><a href="#">이벤트</a></li>
		<li><a href="${pageContext.request.contextPath}/post/list.do?menu=Community&category=NOTICE">커뮤니티</a></li>
	</ul>
</header>