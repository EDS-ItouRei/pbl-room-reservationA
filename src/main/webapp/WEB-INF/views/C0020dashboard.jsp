<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>DashBoard here</title>
  <jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>

    <jsp:include page="/WEB-INF/views/common/header.jsp" />
    

	<h1>ダッシュボード</h1>
	<p>
	<div>
		<c:out value="${sessionScope.loginAccount.name}" />
		さん
		<c:choose>
			<c:when test="${sessionScope.loginAccount.role == 1}">(総務)</c:when>
			<c:when test="${sessionScope.loginAccount.role == 2}">(一般)</c:when>
			<c:when test="${sessionScope.loginAccount.role == 99}">(管理者)</c:when>
		</c:choose>
	</div>
	</p>
	<h2>自分の今後の予定</h2>

	<c:choose>
		<c:when test="${not empty c0020List }">
			<table border="1">
				<tr>
					<th>利用日</th>
					<th>時間</th>
					<th>会議室</th>
					<th>件名</th>
					<th>操作</th>
				</tr>

				<c:forEach var="c" items="${c0020List}">
					<tr>
						<td><c:out value="${c.reservationDate }" /></td>
						<td><c:out value="${c.startTime }" /> <c:out
								value="${c.endTime }" /></td>
						<td><c:out value="${c.roomName }" /></td>
						<td><c:out value="${c.purpose }" /></td>

						<td>
							<!-- アカウント管理の詳細 --> <a
							href="${pageContext.request.contextPath}/reservations?action=detail&id=${c.reservationId}">詳細</a>
						</td>
					</tr>
				</c:forEach>

			</table>
		</c:when>

		<c:otherwise>
			<p>
				<c:out value="${schedule}" />
			</p>
		</c:otherwise>

	</c:choose>

	<br>

	<h2>メニュー</h2>

	<div>
		<!-- S0010へ -->
		<a href="${pageContext.request.contextPath}/reservations?action=new">予約登録</a>
	</div>

	<div>
		<!-- S0020へ -->
		<a
			href="${pageContext.request.contextPath}/reservations?action=search">予約検索</a>
	</div>

	<div>
		<!-- S0030へ -->
		<!-- 要件定義上、アカウント管理は総務・管理者のみが行えるようになる！ -->
		<c:if test="${loginAccount.role == 1 || loginAccount.role == 99 }">
			<a href="${pageContext.request.contextPath}/accounts?action=new">アカウント登録</a>
		</c:if>
	</div>

	<div>
		<!-- S0040へ -->
		<!-- 上記の要件定義上、同様の内容！ -->
		<c:if test="${loginAccount.role == 1 || loginAccount.role == 99 }">
			<a href="${pageContext.request.contextPath}/accounts?action=search">アカウント検索</a>
		</c:if>
	</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>