<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>予約詳細表示</title>
    
    <jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>

<body>

<jsp:include page="/WEB-INF/views/common/header.jsp" />

<h2>予約詳細表示</h2>

<table border="1">

    <tr>
        <th>会議室</th>
        <td><c:out value="${reservation.roomName}" /></td>
    </tr>

    <tr>
        <th>予約者</th>
        <td><c:out value="${reservation.name}" /></td>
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
    <td><c:out value="${reservation.note }"/></td>
    </tr>

</table>

<br>

<!-- 自分の予約または管理者のみ編集・削除可能 -->
<c:if test="${canEdit}">

    <!-- 編集 -->
    <form action="${pageContext.request.contextPath}/reservations"
          method="get" style="display:inline;">

        <input type="hidden" name="action" value="edit">

        <input type="hidden" name="id"
               value="${reservation.reservationId}">

        <button type="submit">編集</button>

    </form>

    <!-- 削除 -->
    <form action="${pageContext.request.contextPath}/reservations"
          method="get" style="display:inline;">

        <input type="hidden" name="action" value="delConfirm">

        <input type="hidden" name="id"
               value="${reservation.reservationId}">

        <button type="submit">削除</button>

    </form>

</c:if>

<!-- キャンセル -->
<form action="${pageContext.request.contextPath}/reservations"
      method="get" style="display:inline;">

    <input type="hidden" name="action" value="list">

    <button type="submit">キャンセル</button>

</form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>