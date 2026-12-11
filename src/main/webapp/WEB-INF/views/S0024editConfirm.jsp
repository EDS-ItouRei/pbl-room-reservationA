<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>予約編集確認</title>
    
    <jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>

<jsp:include page="/WEB-INF/views/common/header.jsp" />

<h2>予約編集確認</h2>

<c:if test="${sessionScope.loginAccount.role == 99}">
    <p>
        予約者：
        <c:out value="${accountName}" />
    </p>
</c:if>


<p>以下の内容で予約を更新します。よろしいですか？</p>

<table border="1">
    <tr>
        <th>会議室</th>
        <td><c:out value="${room.roomName}" /></td>
    </tr>
    <tr>
        <th>利用日</th>
        <td><c:out value="${reservation.reservationDate}" /></td>
    </tr>
    <tr>
        <th>開始時刻</th>
        <td><c:out value="${reservation.startTime}" /></td>
    </tr>
    <tr>
        <th>終了時刻</th>
        <td><c:out value="${reservation.endTime}" /></td>
    </tr>
    <tr>
        <th>利用人数</th>
        <td><c:out value="${reservation.attendees}" /></td>
    </tr>
    <tr>
        <th>件名</th>
        <td><c:out value="${reservation.purpose}" /></td>
    </tr>
    <tr>
        <th>備考</th>
        <td><c:out value="${reservation.note}" /></td>
    </tr>
</table>

<br>

<!-- 更新確定 -->
<form action="${pageContext.request.contextPath}/reservations"
      method="post" style="display:inline;">

    <input type="hidden" name="action" value="update">

    <button type="submit">更新</button>
</form>

<!-- 戻る -->
<form action="${pageContext.request.contextPath}/reservations"
      method="post" style="display:inline;">

    <input type="hidden" name="action" value="editBack">

    <button type="submit">戻る</button>
</form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>