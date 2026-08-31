<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <title>farmstory::post/post-modify</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/global-style/reset.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/global-style/global-header.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/global-style/global-footer.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/global-style/global-main-style.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/post/post-form.css">
	<script src="${pageContext.request.contextPath}/js/post/postValidation.js"></script>
</head>

<body>
    <div id="container">
        <%@ include file="/WEB-INF/views/global/_header.jsp" %>
        <%@ include file="/WEB-INF/views/global/_global-sub-banner.jsp" %>
        <main>
            <%@ include file="/WEB-INF/views/global/_global-aside.jsp" %>
            <article class="main-content">
                <%@ include file="/WEB-INF/views/global/_main-content-header.jsp" %>
                <section>
                    <span class="post-list-header-text">글수정</span>
                    <form class="post-form" action="${pageContext.request.contextPath}/post/modify.do" method="post" enctype="multipart/form-data">
                    	<input type="hidden" name="writerId" value="${postDTO.writerId}"/>
                    	<input type="hidden" name="id" value="${postDTO.id}"/>
						<input type="hidden" name="menu" value="${menu}"/>
						<input type="hidden" name="category" value="${category}"/>
						<input type="hidden" name="page" value="${page}"/>
                        <table border="0">
                            <tr class="title-row">
                                <th>제목</th>
                                <td><Input type="text" name="title" placeholder="제목을 입력하세요." value="${postDTO.title}"></Input></td>
                            </tr>
                            <tr class="file-row">
                                <th>파일</th>
                                <td>
	                                 <c:choose>
										<c:when test="${postDTO.files.size() gt 0}">
											<c:forEach var="postFileDTO" items="${postDTO.files}">
												<div>
													<span>${postFileDTO.file.originalName} ${postFileDTO.downloadCount}회 다운로드</span>&nbsp;
												</div>
											</c:forEach>
										</c:when>
										<c:otherwise>
											<p>등록된 파일이 없습니다.</p>
										</c:otherwise>
									</c:choose>
								</td>
                            </tr>
                           
                            <tr class="content-row">
                                <th>내용</th>
                                <td><textarea name="content">${postDTO.content}</textarea></td>
                            </tr>
                            <tr class="file-row">
                                <th>새 파일</th>
                                <td>
                                    <p class="file-notice">최대 2개 파일 첨부 가능, 각 파일당 최대 10MB까지 가능</p>
                                    <Input type="file" name="file1">
                                    <Input type="file" name="file2">
                                </td>
                            </tr>
                        </table>
                        <div class="button-box">
                            <a href="${pageContext.request.contextPath}/post/view.do?menu=${menu}&category=${category}&id=${postDTO.id}&page=${page}">취소</a>
                            <input type="submit" value="수정완료">
                        </div>
                    </form>
                </section>
            </article>
        </main>
        <%@ include file="/WEB-INF/views/global/_footer.jsp" %>
    </div>
</body>

</html>