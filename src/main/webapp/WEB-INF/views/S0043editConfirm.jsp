<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>アカウント詳細編集確認</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
	<h2>アカウント詳細編集確認</h2>

	<p>変更後のアカウント情報を確認します。 内容に誤りがなければ「OK」を押して更新を確定してください。</p>

	<table border="1">
		<tr>
			<th>氏名</th>
			<td><c:out value="${sessionScope.editAccount.name}" /></td>
		</tr>

		<tr>
			<th>メールアドレス</th>
			<td><c:out value="${sessionScope.editAccount.mail}" /></td>
		</tr>

		<tr>
			<th>ロール</th>
			<td><c:choose>
					<c:when test="${sessionScope.editAccount.role == 1}">
                    総務
                </c:when>
					<c:when test="${sessionScope.editAccount.role == 2}">
                    一般
                </c:when>
					<c:when test="${sessionScope.editAccount.role == 99}">
                    管理者
                </c:when>
				</c:choose></td>
		</tr>
	</table>

	<br>

	<!-- 更新確定 -->
	<form action="${pageContext.request.contextPath}/accounts"
		method="post" style="display: inline;">

		<input type="hidden" name="action" value="update">

		<button type="submit">OK</button>
	</form>

	<!-- キャンセル -->
	<form action="${pageContext.request.contextPath}/accounts"
		method="post" style="display: inline;">

		<input type="hidden" name="action" value="editBack">

		<button type="submit">キャンセル</button>
	</form>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>