<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>S0020serach.jsp here</title>

<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>

<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<h1>予約検索</h1>

	<form action="${pageContext.request.contextPath}/reservations"
		method="get">

		<!-- actionをURLに記載するのはよくないので、<input>からデータを取得する！ -->

		<input type="hidden" name="action" value="list">

		<div>
			<label for="d">会議室</label> <select name="room_id" id="d">
				<option value="">指定なし</option>

				<c:forEach var="room" items="${roomList}">
					<option value="${room.roomId}">
						<c:out value="${room.roomName }" />
					</option>
				</c:forEach>
			</select>
		</div>



		<div>
			<label for="b">利用日(from)</label> <input type="date" id="b"
				name="startDate" value="">
		</div>

		<div>
			<label for="c">利用日(to)</label> <input type="date" id="c"
				name="endDate" value="">
		</div>


		<div>
			<label for="a">予約者</label> <select name="account_id" id="a">

				<!-- 一覧全体を見れるようにすべきかどうか！ -->

				<!-- 初期値をログインした人になってほしい！ -->
				<option value="${sessionScope.loginAccount.accountId}">
					<c:out value="${sessionScope.loginAccount.name}" />
				</option>
				<c:forEach var="account" items="${accountList}">
					<option value="${account.accountId}">
						<c:out value="${account.name }" />
					</option>

				</c:forEach>

			</select>
		</div>

		<div>
			<button type="submit">🔎検索</button>
		</div>

		<!-- type="reset"にするだけで、記載している内容がすべてクリアされる！ -->
		<div>
			<button type="reset">✨クリア</button>
		</div>

	</form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>