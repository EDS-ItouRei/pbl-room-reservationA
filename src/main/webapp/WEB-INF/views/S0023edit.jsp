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

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-pencil"></i>予約編集</h1>
					<p class="sky-desc">予約内容を編集します。変更後、内容確認画面で更新内容を確認できます。</p>
				</div>
			</div>

			<!-- ===== 右：編集フォーム ===== -->
			<div class="col-lg-9">

				<!-- 一般エラー -->
				<c:if test="${not empty errors.general}">
					<div class="alert alert-danger" role="alert">
						<i class="bi bi-exclamation-circle"></i><c:out value="${errors.general}" />
					</div>
				</c:if>

				<!-- 入力エラー時は送信値、それ以外は予約データを表示 -->
				<c:set var="editingError" value="${not empty errors}" />

				<div class="glass">
					<form action="${pageContext.request.contextPath}/reservations"
						method="post" class="glass-body" novalidate>
						<input type="hidden" name="action" value="editConfirm">
						<input type="hidden" name="reservationId"
							value="${editingError ? fn:escapeXml(param.reservationId) : reservation.reservationId}">

						<!-- 予約者名（表示専用・管理者のみ） -->
						<c:if test="${sessionScope.loginAccount.role == 99}">
							<dl class="detail mb-3">
								<dt>予約者</dt>
								<dd><c:out value="${accountName}" /></dd>
							</dl>
						</c:if>

						<!-- 会議室 -->
						<div class="mb-3">
							<label for="roomId" class="form-label">会議室<span class="req">*</span></label>
							<select id="roomId" name="roomId" class="form-select" required>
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
									value="${editingError ? fn:escapeXml(param.reservationDate) : reservation.reservationDate}"
									required>
								<c:if test="${not empty errors.reservationDate}">
									<span class="error"><c:out value="${errors.reservationDate}" /></span>
								</c:if>
							</div>

							<!-- 開始時刻 -->
							<div class="col-md-3">
								<label for="startTime" class="form-label">開始時刻<span class="req">*</span></label>
								<input type="time" id="startTime" name="startTime"
									class="form-control"
									value="${editingError ? fn:escapeXml(param.startTime) : reservation.startTime}"
									required>
								<c:if test="${not empty errors.startTime}">
									<span class="error"><c:out value="${errors.startTime}" /></span>
								</c:if>
							</div>

							<!-- 終了時刻 -->
							<div class="col-md-3">
								<label for="endTime" class="form-label">終了時刻<span class="req">*</span></label>
								<input type="time" id="endTime" name="endTime"
									class="form-control"
									value="${editingError ? fn:escapeXml(param.endTime) : reservation.endTime}"
									required>
								<c:if test="${not empty errors.endTime}">
									<span class="error"><c:out value="${errors.endTime}" /></span>
								</c:if>
							</div>

							<!-- 予約人数 -->
							<div class="col-md-3">
								<label for="attendees" class="form-label">予約人数<span class="req">*</span></label>
								<input type="number" id="attendees" name="attendees" min="1"
									class="form-control"
									value="${editingError ? fn:escapeXml(param.attendees) : reservation.attendees}"
									required>
								<c:if test="${not empty errors.attendees}">
									<span class="error"><c:out value="${errors.attendees}" /></span>
								</c:if>
							</div>

							<!-- 予約重複エラー（行全体の下に表示） -->
							<c:if test="${not empty errors.time}">
								<div class="col-12 mt-1">
									<span class="error"><c:out value="${errors.time}" /></span>
								</div>
							</c:if>
						</div>

						<!-- 件名 -->
						<div class="mb-3">
							<label for="purpose" class="form-label">件名<span class="req">*</span></label>
							<input type="text" id="purpose" name="purpose" maxlength="100"
								class="form-control"
								value="${editingError ? fn:escapeXml(param.purpose) : fn:escapeXml(reservation.purpose)}"
								required>
							<c:if test="${not empty errors.purpose}">
								<span class="error"><c:out value="${errors.purpose}" /></span>
							</c:if>
						</div>

						<!-- 備考 -->
						<div class="mb-4">
							<label for="note" class="form-label">備考</label>
							<textarea id="note" name="note" maxlength="400" rows="4"
								class="form-control">${editingError ? fn:escapeXml(param.note) : fn:escapeXml(reservation.note)}</textarea>
							<c:if test="${not empty errors.note}">
								<span class="error"><c:out value="${errors.note}" /></span>
							</c:if>
						</div>

						<!-- ボタン -->
						<div class="d-flex gap-2">
							<button type="submit" class="btn btn-primary px-4 py-2">
								<i class="bi bi-check2"></i>更新
							</button>
							<a class="btn btn-ghost px-3 py-2"
								href="${pageContext.request.contextPath}/reservations?action=detail&amp;id=${editingError ? fn:escapeXml(param.reservationId) : reservation.reservationId}">
								<i class="bi bi-x-lg"></i>キャンセル
							</a>
						</div>

					</form>
				</div>
			</div>

		</div>
	</main>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>