<!-- S0011 予約登録確認画面 -->
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">

<head>
    <meta charset="UTF-8">
    <title>予約登録確認</title>
    
    <jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>

<body>

<jsp:include page="/WEB-INF/views/common/header.jsp" />

    <!-- S0011 画面タイトル -->
    <h1 class="page-title">予約登録確認</h1>

    <!-- S0011 画面説明 -->
    <p class="page-description">
        入力した予約情報を確認します。
        内容に誤りがなければ「確定」を押して予約を確定してください。
    </p>

    <!-- 予約内容確認 -->
    <table>

        <!-- 会議室 -->
        <tr>
            <th>会議室</th>
            <td>
                <c:out value="${sessionScope.newReservationRoom.roomName}"/>
            </td>
        </tr>

        <!-- 利用日 -->
        <tr>
            <th>利用日</th>
            <td>
                <c:out value="${sessionScope.newReservation.reservationDate}"/>
            </td>
        </tr>

        <!-- 開始時刻 -->
        <tr>
            <th>開始時刻</th>
            <td>
                <c:out value="${sessionScope.newReservation.startTime}"/>
            </td>
        </tr>

        <!-- 終了時刻 -->
        <tr>
            <th>終了時刻</th>
            <td>
                <c:out value="${sessionScope.newReservation.endTime}"/>
            </td>
        </tr>

        <!-- 予約人数 -->
        <tr>
            <th>予約人数</th>
            <td>
                <c:out value="${sessionScope.newReservation.attendees}"/>人
            </td>
        </tr>

        <!-- 件名 -->
        <tr>
            <th>件名</th>
            <td>
                <c:out value="${sessionScope.newReservation.purpose}"/>
            </td>
        </tr>

        <!-- 備考 -->
        <tr>
            <th>備考</th>
            <td>
                <c:out value="${sessionScope.newReservation.note}"/>
            </td>
        </tr>

    </table>

    <form action="${pageContext.request.contextPath}/reservations"
          method="post">

        <button type="submit" name="action" value="insert">
            確定
        </button>

        <button type="submit" name="action" value="newBack">
            キャンセル
        </button>

    </form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>