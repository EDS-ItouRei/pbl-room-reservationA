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

			<!-- ===== 右：予約登録フォーム ===== -->
			<div class="col-lg-9">

				<!-- 追加内容 -->
				<c:if test="${not empty errorMessage.common}">
					<div class="alert alert-danger" role="alert">
						<i class="bi bi-exclamation-circle"></i><c:out value="${errorMessage.common}"/>
					</div>
				</c:if>

				<div class="glass">
					<form action="${pageContext.request.contextPath}/reservations"
						method="post" class="glass-body" novalidate>

						<!-- 会議室 -->
						<div class="mb-3">
							<div class="room-label-row">
								<label for="roomId" class="form-label">会議室<span class="req">*</span></label>
								<button type="button" class="room-info-link" data-room-info="roomId"
									aria-controls="roomInfo" aria-expanded="false">
									<i class="bi bi-info-circle"></i>会議室詳細情報
								</button>
							</div>
							<select id="roomId" name="roomId" class="form-select">
								<option value="">選択してください</option>
								<c:forEach var="room" items="${rooms}">
									<option value="${room.roomId}"
										${roomId == room.roomId ? 'selected' : ''}>
										<c:out value="${room.roomName}" />（<c:out value="${room.floor}" />・<c:out value="${room.capacity}" />名）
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

				<!-- ===== 会議室詳細情報（ポップアップ）：rooms（DB）＋ 設備・内線番号 ===== -->
		<div class="room-pop" id="roomInfo" role="dialog" aria-labelledby="roomInfoTitle" tabindex="-1" hidden>
			<div class="room-pop-head">
				<div>
					<div class="room-pop-title" id="roomInfoTitle"><i class="bi bi-building"></i>会議室詳細情報</div>
					<div class="room-pop-sub">行をクリックすると、その会議室を選択できます</div>
				</div>
				<button type="button" class="room-pop-close" aria-label="閉じる"><i class="bi bi-x-lg"></i></button>
			</div>
			<div class="room-pop-body">
				<table class="room-table">
					<thead>
						<tr>
							<th aria-label="選択中"></th>
							<th>会議室</th>
							<th>所在階</th>
							<th class="num">定員</th>
							<th>設備</th>
							<th class="num">内線番号</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="room" items="${rooms}">
							<%-- 設備・内線番号（DBにない情報を room_id で追加） --%>
							<c:choose>
								<c:when test="${room.roomId == 1}"><c:set var="equip" value="プロジェクター、ホワイトボード" /><c:set var="ext" value="301" /></c:when>
								<c:when test="${room.roomId == 2}"><c:set var="equip" value="ホワイトボード" /><c:set var="ext" value="302" /></c:when>
								<c:when test="${room.roomId == 3}"><c:set var="equip" value="大型モニター" /><c:set var="ext" value="401" /></c:when>
								<c:when test="${room.roomId == 4}"><c:set var="equip" value="プロジェクター、マイク" /><c:set var="ext" value="501" /></c:when>
								<c:when test="${room.roomId == 5}"><c:set var="equip" value="" /><c:set var="ext" value="101" /></c:when>
								<c:when test="${room.roomId >= 6 && room.roomId <= 8}"><c:set var="equip" value="Webカメラ、ヘッドセット" /><c:set var="ext" value="" /></c:when>
								<c:when test="${room.roomId == 9}"><c:set var="equip" value="ホワイトボード" /><c:set var="ext" value="2201" /></c:when>
								<c:otherwise><c:set var="equip" value="" /><c:set var="ext" value="" /></c:otherwise>
							</c:choose>
							<tr data-room-id="${room.roomId}">
								<td class="chk"><i class="bi bi-check2"></i></td>
								<td><c:out value="${room.roomName}" /></td>
								<td><c:out value="${room.floor}" /></td>
								<td class="num"><c:out value="${room.capacity}" /></td>
								<td class="${empty equip ? 'none' : ''}"><c:out value="${empty equip ? '—' : equip}" /></td>
								<td class="num ${empty ext ? 'none' : ''}"><c:out value="${empty ext ? '—' : ext}" /></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>
	</main>

<script src="${pageContext.request.contextPath}/js/room-info.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>