<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>アカウント詳細編集</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<h1>アカウント詳細編集</h1>
	<p>アカウント情報を編集します。パスワードは入力した場合のみ変更されます。</p>

	<%-- S0043キャンセル時は backAccount、それ以外は account を表示 --%>
	<c:set var="acc" value="${not empty backAccount ? backAccount : account}" />

	<c:if test="${not empty errormessage}">
		<p style="color: red;"><c:out value="${errormessage}" /></p>
	</c:if>

	<form action="${pageContext.request.contextPath}/accounts" method="post">
		<input type="hidden" name="action" value="editConfirm">

		<label for="name">氏名</label><br>
		<input type="text" id="name" name="name" value="<c:out value='${acc.name}'/>"><br>

		<label for="mail">メールアドレス</label><br>
		<input type="text" id="mail" name="mail" value="<c:out value='${acc.mail}'/>"><br>

		<%-- パスワードは常に空欄で表示 --%>
		<label for="password">パスワード（変更する場合のみ）</label><br>
		<input type="password" id="password" name="password"><br>

		<label for="passwordConfirm">パスワード（確認）</label><br>
		<input type="password" id="passwordConfirm" name="passwordConfirm" placeholder="空欄の場合は変更なし"><br>

		<label for="role">ロール</label><br>
		<select name="role" id="role">
			<option value="2" ${acc.role == 2 ? 'selected' : ''}>一般</option>
			<option value="1" ${acc.role == 1 ? 'selected' : ''}>総務</option>
			<%-- 管理者：操作者が管理者、または変更前が管理者の場合のみ表示 --%>
			<c:if test="${loginAccount.role == 99 || beforeRole == 99}">
				<option value="99" ${acc.role == 99 ? 'selected' : ''}>管理者</option>
			</c:if>
		</select>
		<br><br>

		<button type="submit">更新</button>
		<a href="${pageContext.request.contextPath}/accounts?action=list">キャンセル</a>
	</form>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>