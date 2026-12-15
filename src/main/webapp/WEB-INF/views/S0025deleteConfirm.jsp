<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>予約削除確認</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-trash3"></i>予約削除確認</h1>
					<p class="sky-desc">この予約を削除します。削除すると元に戻せないため、内容をよく確認してください。</p>
				</div>
			</div>

			<!-- ===== 右：警告 + 削除対象 ===== -->
			<div class="col-lg-9">

				<div class="warn-bar" role="alert">
					<i class="bi bi-exclamation-triangle-fill"></i>この予約を削除します。よろしいですか？
				</div>

				<div class="glass">
					<div class="glass-body">

						<dl class="detail">
							<dt>会議室</dt>
							<dd><c:out value="${room.roomName}" /></dd>

							<dt>利用日</dt>
							<dd><c:out value="${fn:replace(reservation.reservationDate, '-', '/')}" /></dd>

							<!-- 時間（開始時刻 ～ 終了時刻） -->
							<dt>時間</dt>
							<dd>
								<c:out value="${reservation.startTime}" />
								～
								<c:out value="${reservation.endTime}" />
							</dd>

							<dt>件名</dt>
<dd><c:out value="${reservation.purpose}" /></dd>

<dt>利用人数</dt>
<dd><c:out value="${reservation.attendees}" />人</dd>

<dt>備考</dt>
<dd><c:out value="${reservation.note}" /></dd>

							<!-- 予約者（管理者のみ表示） -->
							<c:if test="${sessionScope.loginAccount.role == 99}">
								<dt>予約者</dt>
								<dd><c:out value="${accountName}" /></dd>
							</c:if>
						</dl>

						<!-- ボタン -->
						<div class="d-flex flex-wrap gap-2 pt-4" style="border-top:1px solid var(--glass-line);">
							<!-- 削除確定 -->
							<form action="${pageContext.request.contextPath}/reservations"
								method="post" class="m-0">
								<input type="hidden" name="action" value="delete">
								<input type="hidden" name="reservationId"
									value="${reservation.reservationId}">
								<button type="submit" class="btn btn-danger px-4 py-2">
									<i class="bi bi-trash3"></i>削除する
								</button>
							</form>
							<!-- キャンセル -->
							<!-- キャンセル -->
<a class="btn btn-ghost px-3 py-2"
   href="${pageContext.request.contextPath}/reservations?action=cancel&amp;from=delete">
    <i class="bi bi-x-lg"></i>キャンセル
</a>
						</div>

					</div>
				</div>
			</div>

		</div>
	</main>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>