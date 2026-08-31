<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">

<head>
	<meta charset="UTF-8">
	<title>farmstory::post/post-view</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/global-style/reset.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/global-style/global-header.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/global-style/global-footer.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/global-style/global-main-style.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/post/post-view.css">
	<script src="${pageContext.request.contextPath}/js/post/commentModify.js"></script>
	<script src="${pageContext.request.contextPath}/js/post/postDeleteConfirm.js"></script>
	<script src="${pageContext.request.contextPath}/js/post/commentDeleteConfirm.js"></script>
	<script src="${pageContext.request.contextPath}/js/post/commentValidation.js"></script>
</head>
<body>
	<div id="container">
		<%@ include file="/WEB-INF/views/global/_header.jsp"%>
		<%@ include file="/WEB-INF/views/global/_global-sub-banner.jsp" %>
		<main>
			<%@ include file="/WEB-INF/views/global/_global-aside.jsp" %>
			<article class="main-content">
				<%@ include file="/WEB-INF/views/global/_main-content-header.jsp" %>
				<section>
					<h2 class="post-header-text">글보기</h2>
					<table border="0" class="main-content-table">
						<tr>
							<th>제목</th>
							<td><input class="view-field" type="text" name="title" value="${postDTO.title}" readonly/></td>
						</tr>
						<tr>
							<th>파일</th>
							<td>
								<c:choose>
									<c:when test="${postDTO.files.size() gt 0}">
										<c:forEach var="postFileDTO" items="${postDTO.files}">
											<p>
												<a href="${pageContext.request.contextPath}/post/fileDownload.do?menu=${menu}&category=${category}&fileId=${postFileDTO.fileId}&postFileId=${postFileDTO.id}">${postFileDTO.file.originalName}</a>&nbsp;
												<span>${postFileDTO.downloadCount}</span>회 다운로드
											</p>
										</c:forEach>
									</c:when>
									<c:otherwise>
										등록된 파일이 없습니다.
									</c:otherwise>
								</c:choose>
							</td>
						</tr>
						<tr>
							<th>내용</th>
							<td>
								<textarea class="view-content" readonly>${postDTO.content}</textarea>
							</td>
						</tr>
					</table>
					<div class="button-box">
						<c:if test="${sessUser.id eq postDTO.writerId}">
							<form action="${pageContext.request.contextPath}/post/delete.do" method="post">
								<input type="hidden" name="writerId" value="${postDTO.writerId}"/>
								<input type="hidden" name="postId" value="${postDTO.id}"/>
								<input type="hidden" name="menu" value="${menu}"/>
								<input type="hidden" name="category" value="${category}"/>
								<input type="hidden" name="page" value="${page}"/>
								<button class="delete-post-button" type="submit">삭제</button> 
							</form>
							<a href="${pageContext.request.contextPath}/post/modify.do?menu=${menu}&category=${category}&id=${postDTO.id}&writerId=${postDTO.writerId}&page=${page}">수정</a> 
						</c:if>
						<a href="${pageContext.request.contextPath}/post/list.do?menu=${menu}&category=${category}&page=${page}">목록</a>
					</div>
					<section class="comments comment-box">
						<h3 class="comment-header">댓글목록</h3>
						<c:choose>
							<c:when test="${postDTO.comments.size() gt 0}">
								<ul class="comment-list">
									<c:forEach var="commentDTO" items="${postDTO.comments}">
										<li class="comment-item">
											<article class="comment-content">
												<p class="comment-info">${commentDTO.writtenAt.substring(0, 10)} ${commentDTO.nickname}</p>
												<textarea class="comment-text" readonly>${commentDTO.content}</textarea>
												
												<form class="comment-edit-form" style="display:none;" action="${pageContext.request.contextPath}/post/commentModify.do" method="post">
													<input type="hidden" name="commentId" value="${commentDTO.id}"/>
													<input type="hidden" name="writerId" value="${commentDTO.writerId}"/>
													<input type="hidden" name="postId" value="${postDTO.id}"/>
													<input type="hidden" name="menu" value="${menu}"/>
													<input type="hidden" name="category" value="${category}"/>
													<input type="hidden" name="page" value="${page}"/>
												    <textarea class="comment-modify-text" name="content">${commentDTO.content}</textarea>
												   	<div class="comment-button-area modify-buttons">
													    <button type="submit" class="comment-modify-confirm-button">수정</button>
														<button type="button" class="comment-modify-cancel-button">취소</button>
													</div>
												</form>
												
												<c:if test="${sessUser.id eq commentDTO.writerId}">
													<div class="comment-button-area default-buttons">
														<form action="${pageContext.request.contextPath}/post/commentDelete.do" method="post">
															<input type="hidden" name="commentId" value="${commentDTO.id}"/>
															<input type="hidden" name="writerId" value="${commentDTO.writerId}"/>
															<input type="hidden" name="postId" value="${postDTO.id}"/>
															<input type="hidden" name="menu" value="${menu}"/>
															<input type="hidden" name="category" value="${category}"/>
															<input type="hidden" name="page" value="${page}"/>
															<button class="comment-delete-button" type="submit">삭제</button> 
														</form>
												
												        <button class="comment-modify-button" type="submit">수정</button> 
													</div>
												</c:if>
											</article>
										</li>
									</c:forEach>
								</ul>
							</c:when>
							<c:otherwise>
								<p>등록된 댓글이 없습니다.</p>
							</c:otherwise>
						</c:choose>
					</section>
					<c:if test="${not empty sessUser}">
						<section class="comment-write comment-box">
							<h3 class="comment-header">댓글쓰기</h3>
							<form class="comment-form" action="${pageContext.request.contextPath}/post/commentRegister.do" method="post">
								<input type="hidden" name="postId" value="${postDTO.id}"/>
								<input type="hidden" name="menu" value="${menu}"/>
								<input type="hidden" name="category" value="${category}"/>
								<input type="hidden" name="page" value="${page}"/>
								<textarea class="comment-write-textarea" name="content"></textarea>
								<div class="comment-write-button-area">
									<button type="reset">취소</button>
									<button type="submit">작성완료</button>
								</div>
							</form>
						</section>
					</c:if>
				</section>
			</article>
		</main>
		<%@ include file="/WEB-INF/views/global/_footer.jsp"%>
	</div>
</body>

</html>