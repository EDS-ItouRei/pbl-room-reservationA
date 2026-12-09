<!--アカウント登録用webページ-->
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<head>
<meta charset="UTF-8">
<title>アカウント登録</title>
</head>

<body>

	<h1>アカウント登録</h1>

	<form action="${pageContext.request.contextPath}/accounts"
		method="post">

		<!-- 氏名 -->
		<p>
			<label for="name">氏名：</label> <input type="text" id="name"
				name="name" maxlength="20" value="${fn:escapeXml(name)}" required>
			<span class="error">${errors.name}</span>

		</p>

		<!-- メールアドレス -->
		<p>
			<label for="mail">メールアドレス：</label> <input type="email" id="mail"
				name="mail" maxlength="100" value="${fn:escapeXml(mail)}" required>
			<span class="error">${errors.mail}</span>
		</p>

		<!-- パスワード -->
		<p>
			<label for="password">パスワード：</label> <input type="password"
				id="password" name="password" maxlength="30" required> <span
				class="error">${errors.password}</span>
		</p>

		<!-- パスワード確認 -->
		<p>
			<label for="passwordConfirm">パスワード（確認）：</label> <input
				type="password" id="passwordConfirm" name="passwordConfirm"
				maxlength="30" required> <span class="error">${errors.passwordConfirm}</span>
		</p>

		<!-- ロール -->
		<p>
			<label for="role">ロール：</label> <select id="role" name="role" required>
				<option value="">選択してください</option>
				<option value="1" ${role == '1'  ? 'selected' : ''}>総務</option>
				<option value="2" ${role == '2'  ? 'selected' : ''}>一般</option>
				<option value="99" ${role == '99' ? 'selected' : ''}>管理者</option>
			</select> <span class="error">${errors.role}</span>
		</p>

		<!-- 登録ボタン -->
		<p>
			<button type="submit" name="action" value="newConfirm">確認</button>
		</p>

	</form>

</body>
</html>