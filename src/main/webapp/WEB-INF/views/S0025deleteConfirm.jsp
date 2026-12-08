<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>予約削除確認</title>
</head>
<body>

<h2>予約削除確認</h2>

<p>以下の予約を削除してもよろしいですか？</p>

<table border="1">
    <tr>
        <th>会議室</th>
        <td><c:out value="${reservation.roomName}" /></td>
    </tr>
    <tr>
        <th>予約者</th>
        <td><c:out value="${reservation.accountName}" /></td>
    </tr>
    <tr>
        <th>利用日</th>
        <td><c:out value="${reservation.reservationDate}" /></td>
    </tr>
    <tr>
        <th>時間</th>
        <td>
            <c:out value="${reservation.startTime}" />
            ～
            <c:out value="${reservation.endTime}" />
        </td>
    </tr>
    <tr>
        <th>件名</th>
        <td><c:out value="${reservation.purpose}" /></td>
    </tr>
</table>

<br>

<!-- 削除確定 -->
<form action="${pageContext.request.contextPath}/reservations"
      method="post" style="display:inline;">

    <input type="hidden" name="action" value="delete">

    <input type="hidden" name="reservationId"
           value="${reservation.reservationId}">

    <button type="submit">削除確定</button>
</form>

<!-- キャンセル -->
<a href="${pageContext.request.contextPath}/reservations?action=detail&amp;id=${reservation.reservationId}">
    キャンセル
</a>

</body>
</html>