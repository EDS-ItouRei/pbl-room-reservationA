<!-- S0011 予約登録確認画面 -->
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>予約登録確認</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-check-circle"></i>予約登録確認</h1>
					<p class="sky-desc">入力した予約内容を確認します。内容に誤りがなければ「OK」を押して登録を確定してください。</p>
				</div>
			</div>

			<!-- ===== 右：予約内容確認 ===== -->
			<div class="col-lg-9">
				<div class="glass">
					<form action="${pageContext.request.contextPath}/reservations"
						method="post" class="glass-body">

						<dl class="detail">
							<!-- 会議室 -->
							<dt>会議室</dt>
							<dd><c:out value="${sessionScope.newReservationRoom.roomName}"/></dd>

							<!-- 利用日 -->
							<dt>利用日</dt>
							<dd><c:out value="${fn:replace(sessionScope.newReservation.reservationDate, '-', '/')}"/></dd>

							<!-- 時間（開始時刻 ～ 終了時刻） -->
							<dt>時間</dt>
							<dd>
								<c:out value="${sessionScope.newReservation.startTime}"/>
								～
								<c:out value="${sessionScope.newReservation.endTime}"/>
							</dd>

							<!-- 予約人数 -->
							<dt>予約人数</dt>
							<dd><c:out value="${sessionScope.newReservation.attendees}"/>名</dd>

							<!-- 件名 -->
							<dt>件名</dt>
							<dd><c:out value="${sessionScope.newReservation.purpose}"/></dd>

							<!-- 備考（未入力なら「—」） -->
							<dt>備考</dt>
							<dd>
								<c:choose>
									<c:when test="${not empty sessionScope.newReservation.note}">
										<c:out value="${sessionScope.newReservation.note}"/>
									</c:when>
									<c:otherwise>—</c:otherwise>
								</c:choose>
							</dd>
						</dl>

						<!-- ボタン -->
						<div class="d-flex gap-2 pt-4" style="border-top:1px solid var(--glass-line);">
							<button type="submit" name="action" value="insert"
								class="btn btn-primary px-4 py-2">
								<i class="bi bi-check2"></i>登録する
							</button>
							<button type="submit" name="action" value="newBack"
								class="btn btn-ghost px-3 py-2">
								<i class="bi bi-x-lg"></i>キャンセル
							</button>
						</div>

					</form>
				</div>
			</div>

		</div>
	</main>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>