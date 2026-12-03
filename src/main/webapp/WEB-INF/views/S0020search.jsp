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
</head>
<body>

	<h1>予約検索</h1>

	<form action="" method="get">

		<div>
			<label for="a">会議室</label> <input type="text" id="a" name="roomName"
				value="指定なし">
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
			<label for="d">予約者</label> <input type="text" id="d" name="name"
				value="">
		</div>

		<div>
			<button type="submit">
				<a href=""> 🔎検索 </a>
			</button>
		</div>

		<div>
			<a href="${pageContext}">✨クリア</a>
		</div>

	</form>

</body>
</html>