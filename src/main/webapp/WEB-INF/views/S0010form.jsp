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

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-calendar-plus"></i>予約登録</h1>
					<p class="sky-desc">会議室・利用日時・予約人数などを入力して、新しい予約を登録します。入力後、内容確認画面で登録内容を確認できます。</p>
				</div>
			</div>
			
			<!-- 追加内容 -->
<c:if test="${not empty errorMessage.common}">
<p style="color: red;"><c:out value="${errorMessage.common}"/></p>
</c:if>
			

			<!-- ===== 右：予約登録フォーム ===== -->
			<div class="col-lg-9">
				<div class="glass">
					<form action="${pageContext.request.contextPath}/reservations"
						method="post" class="glass-body" novalidate>

						<!-- 会議室 -->
						<div class="mb-3">
							<label for="roomId" class="form-label">会議室<span class="req">*</span></label>
							<select id="roomId" name="roomId" class="form-select">
								<option value="">選択してください</option>
								<c:forEach var="room" items="${rooms}">
									<option value="${room.roomId}"
										${roomId == room.roomId ? 'selected' : ''}>
										<c:out value="${room.roomName}" />（<c:out value="${room.floor}" />階・<c:out value="${room.capacity}" />名）
									</option>
								</c:forEach>
							</select>
							<c:if test="${not empty errors.roomId}">
								<span class="error"><c:out value="${errors.roomId}" /></span>
							</c:if>
						</div>

						<div class="row g-3 mb-3">
							<!-- 利用日 -->
							<div class="col-md-3">
								<label for="reservationDate" class="form-label">利用日<span class="req">*</span></label>
								<input type="date" id="reservationDate" name="reservationDate"
									class="form-control"
									value="<c:out value='${reservationDate}'/>">
								<div class="form-text">初期値は本日です</div>
								<c:if test="${not empty errors.reservationDate}">
									<span class="error"><c:out value="${errors.reservationDate}" /></span>
								</c:if>
							</div>

							<!-- 開始時刻 -->
							<div class="col-md-3">
								<label for="startTime" class="form-label">開始時刻<span class="req">*</span></label>
								<input type="time" id="startTime" name="startTime"
									class="form-control"
									value="<c:out value='${startTime}'/>">
								<c:if test="${not empty errors.startTime}">
									<span class="error"><c:out value="${errors.startTime}" /></span>
								</c:if>
							</div>

							<!-- 終了時刻 -->
							<div class="col-md-3">
								<label for="endTime" class="form-label">終了時刻<span class="req">*</span></label>
								<input type="time" id="endTime" name="endTime"
									class="form-control"
									value="<c:out value='${endTime}'/>">
								<c:if test="${not empty errors.endTime}">
									<span class="error"><c:out value="${errors.endTime}" /></span>
								</c:if>
							</div>

							<!-- 予約人数 -->
							<div class="col-md-3">
								<label for="attendees" class="form-label">予約人数<span class="req">*</span></label>
								<input type="number" id="attendees" name="attendees" min="1" max="999"
									class="form-control" placeholder="例：4"
									value="<c:out value='${attendees}'/>">
								<c:if test="${not empty errors.attendees}">
									<span class="error"><c:out value="${errors.attendees}" /></span>
								</c:if>
							</div>
						</div>

						<!-- 件名 -->
						<div class="mb-3">
							<label for="purpose" class="form-label">件名<span class="req">*</span></label>
							<input type="text" id="purpose" name="purpose"
								class="form-control" placeholder="例：定例会議"
								value="<c:out value='${purpose}'/>">
							<c:if test="${not empty errors.purpose}">
								<span class="error"><c:out value="${errors.purpose}" /></span>
							</c:if>
						</div>

						<!-- 備考 -->
						<div class="mb-4">
							<label for="note" class="form-label">備考</label>
							<textarea id="note" name="note" rows="4"
								class="form-control"><c:out value="${note}" /></textarea>
							<c:if test="${not empty errors.note}">
								<span class="error"><c:out value="${errors.note}" /></span>
							</c:if>
						</div>

						<!-- 登録ボタン -->
						<button type="submit" name="action" value="newConfirm"
							class="btn btn-primary px-4 py-2">
							<i class="bi bi-check2"></i>登録
						</button>

					</form>
				</div>
			</div>

		</div>
	</main>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>