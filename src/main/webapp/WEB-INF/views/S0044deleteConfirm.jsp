<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>アカウント削除確認</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>

<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<h2>アカウント削除確認</h2>

	<p>このアカウントを削除します。削除すると元に戻せないため、内容をよく確認してください。管理者ロールのアカウント、予約を1件以上持つアカウント、ログイン中の自分自身のアカウントは削除できません。</p>

	<p>このアカウントを削除します。よろしいですか？</p>

	<!-- エラーメッセージ表示 -->
	<c:if test="${not empty errormessage}">
		<p style="color: red;">
			<c:out value="${errormessage}" />
		</p>
	</c:if>

	<table border="1">
		<tr>
			<th>氏名</th>
			<td><c:out value="${account.name}" /></td>
		</tr>

		<tr>
			<th>メールアドレス</th>
			<td><c:out value="${account.mail}" /></td>
		</tr>

		<tr>
			<th>ロール</th>
			<td><c:choose>
					<c:when test="${account.role == 1}">
                        総務
                    </c:when>
					<c:when test="${account.role == 2}">
                        一般
                    </c:when>
					<c:when test="${account.role == 99}">
                        管理者
                    </c:when>
				</c:choose></td>
		</tr>
	</table>

	<br>

	<!-- 削除確定 -->
	<form action="${pageContext.request.contextPath}/accounts"
		method="post" style="display: inline;">

		<input type="hidden" name="action" value="delete"> <input
			type="hidden" name="id" value="${account.accountId}">
		<!-- エラーがあった場合、OKボタンを無効化 -->
		<button type="submit"
			${not empty errormessage ? 'disabled="disabled"' : ''}>OK（削除）</button>

	</form>

	<!-- キャンセル -->
	<a href="${pageContext.request.contextPath}/accounts?action=list">キャンセル
	</a>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>