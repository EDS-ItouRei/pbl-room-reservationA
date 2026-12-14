<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>予約編集確認</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-check-circle"></i>予約編集確認</h1>
					<p class="sky-desc">変更後の予約内容を確認します。内容に誤りがなければ「OK」を押して更新を確定してください。</p>
				</div>
			</div>

			<!-- ===== 右：変更内容確認 ===== -->
			<div class="col-lg-9">
				<div class="glass">
					<div class="glass-body">

						<dl class="detail">
							<!-- 予約者（管理者のみ表示） -->
							<c:if test="${sessionScope.loginAccount.role == 99}">
								<dt>予約者</dt>
								<dd><c:out value="${accountName}" /></dd>
							</c:if>

							<dt>会議室</dt>
							<dd><c:out value="${room.roomName}" /></dd>

							<dt>利用日</dt>
							<dd><c:out value="${reservation.reservationDate}" /></dd>

							<!-- 時間（開始時刻 ～ 終了時刻） -->
							<dt>時間</dt>
							<dd>
								<c:out value="${reservation.startTime}" />
								～
								<c:out value="${reservation.endTime}" />
							</dd>

							<dt>予約人数</dt>
							<dd><c:out value="${reservation.attendees}" />名</dd>

							<dt>件名</dt>
							<dd><c:out value="${reservation.purpose}" /></dd>

							<!-- 備考（未入力なら「—」） -->
							<dt>備考</dt>
							<dd>
								<c:choose>
									<c:when test="${not empty reservation.note}">
										<c:out value="${reservation.note}" />
									</c:when>
									<c:otherwise>—</c:otherwise>
								</c:choose>
							</dd>
						</dl>

						<!-- ボタン -->
						<div class="d-flex flex-wrap gap-2 pt-4" style="border-top:1px solid var(--glass-line);">
							<!-- 更新確定 -->
							<form action="${pageContext.request.contextPath}/reservations"
								method="post" class="m-0">
								<input type="hidden" name="action" value="update">
								<button type="submit" class="btn btn-primary px-4 py-2">
									<i class="bi bi-check2"></i>編集する
								</button>
							</form>
							<!-- 戻る -->
							<form action="${pageContext.request.contextPath}/reservations"
								method="post" class="m-0">
								<input type="hidden" name="action" value="editBack">
								<button type="submit" class="btn btn-ghost px-3 py-2">
									<i class="bi bi-x-lg"></i>キャンセル
								</button>
							</form>
						</div>

					</div>
				</div>
			</div>

		</div>
	</main>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>