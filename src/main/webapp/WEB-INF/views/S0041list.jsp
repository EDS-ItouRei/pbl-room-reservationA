<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>S0041jsp here</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<h1>アカウント検索結果一覧</h1>

	<c:choose>
		<c:when test="${not empty accountList }">
			<table border="1">

				<tr>
					<th>操作</th>
					<th>アカウントID</th>
					<th>氏名</th>
					<th>メールアドレス</th>
					<th>ロール</th>
				</tr>

				<c:forEach var="a" items="${accountList }">
					<tr>
						<td><a
							href="${pageContext.request.contextPath}/accounts?action=edit&&id=${a.accountId}">編集
						</a> <c:if test="${loginAccount.accountId != a.accountId }">
								<a
									href="${pageContext.request.contextPath}/accounts?action=delConfirm&&id=${a.accountId}">削除
								</a>
							</c:if></td>
						<td><c:out value="${a.accountId }" /></td>
						<td><c:out value="${a.name }" /></td>
						<td><c:out value="${a.mail }" /></td>
						<td><c:choose>
								<c:when test="${a.role == 1 }">総務</c:when>
								<c:when test="${a.role == 2 }">一般</c:when>
								<c:when test="${a.role == 99 }">管理者</c:when>
							</c:choose></td>
					</tr>
				</c:forEach>

			</table>
		</c:when>
		<c:otherwise>
			<p style="color: red;">
				<c:out value="${errorMessage}" />
			</p>
		</c:otherwise>
	</c:choose>

	<c:if test="${not empty errormessage}">
	<p style="color:red ;"><c:out value="${errormessage }"/></p>
	</c:if>
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>