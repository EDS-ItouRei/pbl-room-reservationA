<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>ログイン画面</title>

<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>

<body>

	<h1>会議室予約システム</h1>

	<form method="post" action="login">

		<label for="mail">メールアドレス</label><br> 
		<input type="email" name="mail" id="mail" maxlength="100" placeholder="taro.yamada@example.com">

		<br>

		<c:if test="${not empty errorMessage}">
			<p class="error">${errorMessage}</p>
		</c:if>


		<label for="password">パスワード</label><br>
		 <input type="password" name="password" id="password" maxlength = "30" placeholder="半角英数字８～３０文字"> <br>

		<c:if test="${not empty errorPassword}">
			<p class="error">${errorPassword}</p>
		</c:if>


		<button type="submit">ログイン</button>

	</form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>