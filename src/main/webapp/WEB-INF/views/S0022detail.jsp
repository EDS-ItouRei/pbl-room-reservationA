<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>予約詳細表示</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-info-circle"></i>予約詳細</h1>
					<p class="sky-desc">予約の詳細内容を確認します。詳細はすべての利用者が参照でき、「編集」「削除」は自分の予約または管理者の場合にだけ表示されます。</p>
				</div>
			</div>

			<!-- ===== 右：予約詳細 ===== -->
			<div class="col-lg-9">
				<div class="glass">
					<div class="glass-body">

						<dl class="detail">
							<dt>会議室</dt>
							<dd><c:out value="${reservation.roomName}" /></dd>

							<dt>利用日</dt>
							<dd><c:out value="${fn:replace(reservation.reservationDate, '-', '/')}" /></dd>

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

							<dt>予約者</dt>
							<dd><c:out value="${reservation.name}" /></dd>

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
						<!-- ボタン -->
<div class="d-flex flex-wrap gap-2 pt-4"
     style="border-top:1px solid var(--glass-line);">

    <!-- 自分の予約または管理者のみ編集・削除可能 -->
    <c:if test="${canEdit}">

        <!-- 編集 -->
        <form action="${pageContext.request.contextPath}/reservations"
              method="get" class="m-0">

            <input type="hidden" name="action" value="edit">
            <input type="hidden" name="id" value="${reservation.reservationId}">

            <!-- 追加：詳細画面から来たことを保存 -->
            <input type="hidden" name="editSource" value="detail">

            <button type="submit" class="btn btn-primary px-4 py-2">
                <i class="bi bi-pencil"></i>編集
            </button>
        </form>

        <!-- 削除 -->
        <form action="${pageContext.request.contextPath}/reservations"
              method="get" class="m-0">

            <input type="hidden" name="action" value="delConfirm">
            <input type="hidden" name="id" value="${reservation.reservationId}">

            <!-- 追加：詳細画面から来たことを保存 -->
            <input type="hidden" name="editSource" value="detail">

            <button type="submit" class="btn btn-danger px-4 py-2">
                <i class="bi bi-trash3"></i>削除
            </button>
        </form>

    </c:if>

    <!-- キャンセル -->
    <a class="btn btn-ghost px-3 py-2"
       href="${pageContext.request.contextPath}/reservations?action=cancel&amp;from=detail">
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