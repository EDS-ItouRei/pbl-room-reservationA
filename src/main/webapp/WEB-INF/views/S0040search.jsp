<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Account Insert here</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
	<h1>アカウント検索</h1>

	<form action="${pageContext.request.contextPath}/accounts" method="get">

		<input type="hidden" name="action" value="list">

		<div>
			<label for="a">氏名(部分一致)</label> <input type="text"
				name="account_name" id="a" value="">
		</div>

		<div>
			<label for="b">メールアドレス</label> <input type="text" name="account_mail"
				value="" id="b">
		</div>

		<div>
			<label for="c">ロール</label> <select name="role" id="c">

				<option value="0">指定なし</option>
				<option value="1">総務</option>
				<option value="2">一般</option>
				<option value="99">管理者</option>

			</select>
		</div>

		<div>
			<button type="submit">🔎検索する</button>
		</div>

		<div>
			<button type="reset">クリア</button>
		</div>

	</form>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>