<!-- S0010 予約登録画面 -->
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>予約登録</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>

<body>

<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<!-- 画面タイトル -->
	<h1 class="page-title">予約登録</h1>

	<!-- 画面説明 -->
	<p class="page-description">会議室・利用日時・予約人数などを入力して、新しい予約を登録します。
		入力後、内容確認画面で登録内容を確認できます。</p>

	<!-- 予約登録フォーム -->
	<form action="${pageContext.request.contextPath}/reservations"
		method="post" novalidate>

		<!-- 会議室 -->
		<p>
			<label for="roomId">会議室：</label> <select id="roomId" name="roomId">
				<option value="">選択してください</option>
				<c:forEach var="room" items="${rooms}">
					<option value="${room.roomId}"
						${roomId == room.roomId ? 'selected' : ''}>
						<c:out value="${room.roomName}" />
					</option>
				</c:forEach>
			</select>
			<c:if test="${not empty errors.roomId}">
				<span class="error"><c:out value="${errors.roomId}" /></span>
			</c:if>
		</p>
		</p>

		<!-- 利用日 -->
		<p>
			<label for="reservationDate">利用日：</label> <input type="date"
				id="reservationDate" name="reservationDate"
				value="<c:out value='${reservationDate}'/>">

			<c:if test="${not empty errors.reservationDate}">
				<span class="error"> <c:out value="${errors.reservationDate}" />
				</span>
			</c:if>
		</p>

		<!-- 開始時刻 -->
		<p>
			<label for="startTime">開始時刻：</label> <input type="time"
				id="startTime" name="startTime"
				value="<c:out value='${startTime}'/>">

			<c:if test="${not empty errors.startTime}">
				<span class="error"> <c:out value="${errors.startTime}" />
				</span>
			</c:if>
		</p>

		<!-- 終了時刻 -->
		<p>
			<label for="endTime">終了時刻：</label> <input type="time" id="endTime"
				name="endTime" value="<c:out value='${endTime}'/>">

			<c:if test="${not empty errors.endTime}">
				<span class="error"> <c:out value="${errors.endTime}" />
				</span>
			</c:if>
		</p>

		<!-- 予約人数 -->
		<p>
			<label for="attendees">予約人数：</label> <input type="number"
				id="attendees" name="attendees" min="1" max="999"
				value="<c:out value='${attendees}'/>">

			<c:if test="${not empty errors.attendees}">
				<span class="error"> <c:out value="${errors.attendees}" />
				</span>
			</c:if>
		</p>

		<!-- 件名 -->
		<p>
			<label for="purpose">件名：</label> <input type="text" id="purpose"
				name="purpose" maxlength="100" value="<c:out value='${purpose}'/>">

			<c:if test="${not empty errors.purpose}">
				<span class="error"> <c:out value="${errors.purpose}" />
				</span>
			</c:if>
		</p>

		<!-- 備考 -->
		<p>
			<label for="note">備考：</label>

			<textarea id="note" name="note" maxlength="400" rows="4" cols="40"><c:out
					value="${note}" /></textarea>

			<c:if test="${not empty errors.note}">
				<span class="error"> <c:out value="${errors.note}" />
				</span>
			</c:if>
		</p>

		<!-- 登録ボタン -->
		<p>
			<button type="submit" name="action" value="newConfirm">登録</button>
		</p>

	</form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
