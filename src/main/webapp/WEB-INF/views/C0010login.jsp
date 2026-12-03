<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>ログイン画面</title>
</head>

<body>

	<h1>会議室予約システム</h1>

	<form method="post" action="${pageContext.request.contextPath}/login">

		<label for="email">メールアドレス</label><br> <input type="text"
			name="email" id="email" maxlength="100"
			placeholder="taro.yamada@example.com"><br>

		<c:if test="${not empty errorMessage}">
			<p>${errorMessage}</p>
		</c:if>


		<label for="password">パスワード</label><br> <input type="password"
			name="password" id="password" maxlength="30"
			placeholder="半角英数字8～30文字"><br>

		<c:if test="${not empty errorPassword}">
			<p>${errorPassword}</p>
		</c:if>

		<button type="submit">ログイン</button>

	</form>

</body>
</html>