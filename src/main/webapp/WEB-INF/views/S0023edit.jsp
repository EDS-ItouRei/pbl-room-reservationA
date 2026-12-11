<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="ja">

<head>
    <meta charset="UTF-8">
    <title>予約詳細編集</title>

    <jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>

<body>

<jsp:include page="/WEB-INF/views/common/header.jsp" />

<h2>予約詳細編集</h2>

<!-- 予約者名（表示専用） -->
<c:if test="${sessionScope.loginAccount.role == 99}">
    <p>
        予約者：
        <c:out value="${accountName}" />
    </p>
</c:if>

<!-- 一般エラー -->
<c:if test="${not empty errors.general}">
    <p style="color:red;">
        <c:out value="${errors.general}" />
    </p>
</c:if>

<!-- 入力エラー時は送信値、それ以外は予約データを表示 -->
<c:set var="editingError" value="${not empty errors}" />

<form action="${pageContext.request.contextPath}/reservations"
      method="post" novalidate>

    <input type="hidden" name="action" value="editConfirm">

    <input type="hidden" name="reservationId"
           value="${editingError ? fn:escapeXml(param.reservationId) : reservation.reservationId}">

    <!-- 会議室 -->
    <p>
        会議室：

        <select name="roomId" required>
            <option value="">選択してください</option>

            <c:forEach var="room" items="${rooms}">
    <option value="${room.roomId}"
        ${not empty errors.roomId
            ? ''
            : (editingError
                ? (room.roomId == param.roomId ? 'selected' : '')
                : (room.roomId == reservation.roomId ? 'selected' : ''))}>
        <c:out value="${room.roomName}" />
    </option>
</c:forEach>
        </select>

        <br>

        <c:if test="${not empty errors.roomId}">
            <span style="color:red;">
                <c:out value="${errors.roomId}" />
            </span>
        </c:if>
    </p>

    <!-- 利用日 -->
    <p>
        利用日：

        <input type="date"
               name="reservationDate"
               value="${editingError ? fn:escapeXml(param.reservationDate) : reservation.reservationDate}"
               required>

        <br>

        <c:if test="${not empty errors.reservationDate}">
            <span style="color:red;">
                <c:out value="${errors.reservationDate}" />
            </span>
        </c:if>
    </p>

    <!-- 開始時刻 -->
    <p>
        開始時刻：

        <input type="time"
               name="startTime"
               value="${editingError ? fn:escapeXml(param.startTime) : reservation.startTime}"
               required>

        <br>

        <c:if test="${not empty errors.startTime}">
            <span style="color:red;">
                <c:out value="${errors.startTime}" />
            </span>
        </c:if>
    </p>

    <!-- 終了時刻 -->
    <p>
        終了時刻：

        <input type="time"
               name="endTime"
               value="${editingError ? fn:escapeXml(param.endTime) : reservation.endTime}"
               required>

        <br>

        <c:if test="${not empty errors.endTime}">
            <span style="color:red;">
                <c:out value="${errors.endTime}" />
            </span>
        </c:if>

        <!-- 予約重複エラー -->
        <c:if test="${not empty errors.time}">
            <br>
            <span style="color:red;">
                <c:out value="${errors.time}" />
            </span>
        </c:if>
    </p>

    <!-- 利用人数 -->
    <p>
        利用人数：

        <input type="number"
               name="attendees"
               min="1"
               value="${editingError ? fn:escapeXml(param.attendees) : reservation.attendees}"
               required>

        <br>

        <c:if test="${not empty errors.attendees}">
            <span style="color:red;">
                <c:out value="${errors.attendees}" />
            </span>
        </c:if>
    </p>

    <!-- 件名 -->
    <p>
        件名：

        <input type="text"
               name="purpose"
               maxlength="100"
               value="${editingError ? fn:escapeXml(param.purpose) : fn:escapeXml(reservation.purpose)}"
               required>

        <br>

        <c:if test="${not empty errors.purpose}">
            <span style="color:red;">
                <c:out value="${errors.purpose}" />
            </span>
        </c:if>
    </p>

    <!-- 備考 -->
    <p>
        備考：

        <textarea name="note"
                  maxlength="400">${editingError ? fn:escapeXml(param.note) : fn:escapeXml(reservation.note)}</textarea>

        <br>

        <c:if test="${not empty errors.note}">
            <span style="color:red;">
                <c:out value="${errors.note}" />
            </span>
        </c:if>
    </p>

    <!-- ボタン -->
    <button type="submit">確認</button>

    <a href="${pageContext.request.contextPath}/reservations?action=detail&amp;id=${editingError ? fn:escapeXml(param.reservationId) : reservation.reservationId}">
        キャンセル
    </a>

</form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>