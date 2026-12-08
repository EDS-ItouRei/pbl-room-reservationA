<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>予約詳細編集</title>
</head>
<body>

<h2>予約詳細編集</h2>

<!-- エラーメッセージ -->
<c:if test="${not empty errors}">
    <ul style="color:red;">
        <c:forEach var="error" items="${errors}">
            <li><c:out value="${error.value}" /></li>
        </c:forEach>
    </ul>
</c:if>

<!-- 入力エラー時は送信値、それ以外は予約データを表示 -->
<c:set var="editingError" value="${not empty errors}" />

<form action="${pageContext.request.contextPath}/reservations" method="post">

    <input type="hidden" name="action" value="editConfirm">

    <input type="hidden" name="reservationId"
           value="${editingError ? fn:escapeXml(param.reservationId) : reservation.reservationId}">

    <p>
        会議室：
        <select name="roomId" required>
            <option value="">選択してください</option>

            <c:forEach var="room" items="${rooms}">
                <option value="${room.roomId}"
                    ${editingError
                        ? (room.roomId == param.roomId ? 'selected' : '')
                        : (room.roomId == reservation.roomId ? 'selected' : '')}>
                    <c:out value="${room.roomName}" />
                </option>
            </c:forEach>
        </select>
    </p>

    <p>
        利用日：
        <input type="date" name="reservationDate"
               value="${editingError ? fn:escapeXml(param.reservationDate) : reservation.reservationDate}"
               required>
    </p>

    <p>
        開始時刻：
        <input type="time" name="startTime"
               value="${editingError ? fn:escapeXml(param.startTime) : reservation.startTime}"
               required>
    </p>

    <p>
        終了時刻：
        <input type="time" name="endTime"
               value="${editingError ? fn:escapeXml(param.endTime) : reservation.endTime}"
               required>
    </p>

    <p>
        利用人数：
        <input type="number" name="attendees" min="1"
               value="${editingError ? fn:escapeXml(param.attendees) : reservation.attendees}"
               required>
    </p>

    <p>
        件名：
        <input type="text" name="purpose" maxlength="100"
               value="${editingError ? fn:escapeXml(param.purpose) : fn:escapeXml(reservation.purpose)}"
               required>
    </p>

    <p>
        備考：
        <textarea name="note" maxlength="400">${editingError ? fn:escapeXml(param.note) : fn:escapeXml(reservation.note)}</textarea>
    </p>

    <button type="submit">確認</button>

    <a href="${pageContext.request.contextPath}/reservations?action=detail&amp;id=${reservation.reservationId}">
        キャンセル
    </a>

</form>

</body>
</html>