<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SerachResult here</title>
</head>
<body>

	<h1>検索結果</h1>

	<table border="1">

		<tr>
			<th>操作</th>
			<th>利用日</th>
			<th>時間</th>
			<th>会議室</th>
			<th>予約人数</th>
			<th>件名</th>
			<th>予約者</th>
		</tr>

		<c:forEach var="r" items="${ReservationWithNames}">
			<tr>
				<td><button>
						<a href="">詳細</a>
					</button>
					<button>
						<a href="">編集</a>
					</button>
					<button>
						<a href="">削除</a></td>
				</button>

				<td><c:out value="${r.reservationDate}" /></td>
				<td><c:out value="${r.startTime }" />-<c:out
						value="${r.endTime }" /></td>
				<td><c:out value="${r.roomName}" /></td>
				<td><c:out value="${r.attendees }" /></td>
				<td><c:out value="${r.purpose }" /></td>
				<td><c:out value="${r.name }" /></td>
			</tr>

		</c:forEach>

	</table>

</body>
</html>