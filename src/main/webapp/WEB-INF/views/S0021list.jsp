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

<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>

<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<h1>検索結果</h1>

	<c:choose>
		<c:when test="${not empty ReservationWithNames }">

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
						<td>
							<button>
								<a
									href="${pageContext.request.contextPath}/reservations?action=detail&id=${r.reservationId}">詳細</a>
							</button>
							<c:if test="${sessionScope.loginAccount.role == 99 or r.accountId == sessionScope.loginAccount.accountId}">
							<button>
								<a
									href="${pageContext.request.contextPath}/reservations?action=edit&id=${r.reservationId}">編集</a>
							</button>
							<button>
								<a
									href="${pageContext.request.contextPath}/reservations?action=delConfirm&id=${r.reservationId}">削除</a>
							</button>
							</c:if>
						</td>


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
		</c:when>

		<c:otherwise>
			<p style="color: red;">
				<c:out value="${errorMessage }" />
			</p>
		</c:otherwise>
	</c:choose>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>