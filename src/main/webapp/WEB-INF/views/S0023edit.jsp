<%@ page contentType="text/html; charset=UTF-8" %>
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

<!-- 一般エラー -->
<c:if test="${not empty errors.general}">
    <p style="color:red;">
        <c:out value="${errors.general}" />
    </p>
</c:if>

<!-- 入力エラー時は送信値、それ以外は予約データを表示 -->
<c:set var="editingError" value="${not empty errors}" />

<form action="${pageContext.request.contextPath}/reservations"
      method="post">

    <input type="hidden" name="action" value="editConfirm">

    <input type="hidden" name="reservationId"
           value="${reservation.reservationId}">

    <!- - 会議室 -->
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

        <br>
        <span style="color:red;">
            <c:out value="${errors.roomId}" />
        </span>
    </p>

    <!-- 利用日 -->
    <p>
        利用日：

        <input type="date"
               name="reservationDate"
               value="${editingError ? fn:escapeXml(param.reservationDate) : reservation.reservationDate}"
               required>

        <br>
        <span style="color:red;">
            <c:out value="${errors.reservationDate}" />
        </span>
    </p>

    <!-- 開始時刻 -->
    <p>
        開始時刻：

        <input type="time"
               name="startTime"
               value="${editingError ? fn:escapeXml(param.startTime) : reservation.startTime}"
               required>

        <br>
        <span style="color:red;">
            <c:out value="${errors.startTime}" />
        </span>
    </p>

    <!-- 終了時刻 -->
    <p>
        終了時刻：

        <input type="time"
               name="endTime"
               value="${editingError ? fn:escapeXml(param.endTime) : reservation.endTime}"
               required>

        <br>
        <span style="color:red;">
            <c:out value="${errors.endTime}" />
        </span>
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
        <span style="color:red;">
            <c:out value="${errors.attendees}" />
        </span>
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
        <span style="color:red;">
            <c:out value="${errors.purpose}" />
        </span>
    </p>

    <!-- 備考 -->
    <p>
        備考：

        <textarea name="note"
                  maxlength="400">${editingError ? fn:escapeXml(param.note) : fn:escapeXml(reservation.note)}</textarea>

        <br>
        <span style="color:red;">
            <c:out value="${errors.note}" />
        </span>
    </p>

    <!-- ボタン -->
    <button type="submit">更新</button>

    <a href="${pageContext.request.contextPath}/reservations?action=detail&amp;id=${reservation.reservationId}">
        キャンセル
    </a>

</form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>