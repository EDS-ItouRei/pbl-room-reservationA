<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>予約検索</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-search"></i>予約検索</h1>
					<p class="sky-desc">会議室・利用日・予約者などの条件を指定して、登録済みの予約を検索します。条件を指定しない場合は、すべての予約が対象になります。</p>
				</div>
			</div>

			<!-- ===== 右：検索フォーム ===== -->
			<div class="col-lg-9">
				<div class="glass">
					<form action="${pageContext.request.contextPath}/reservations"
						method="get" class="glass-body">
						<!-- actionをURLに記載するのはよくないので、<input>からデータを取得する！ -->
						<input type="hidden" name="action" value="list">

						<!-- 会議室 -->
						<div class="mb-3">
							<label for="d" class="form-label">会議室</label>
							<select name="room_id" id="d" class="form-select">
								<option value="">指定なし</option>
								<c:forEach var="room" items="${roomList}">
									<option value="${room.roomId}">
										<c:out value="${room.roomName }" />
									</option>
								</c:forEach>
							</select>
						</div>

						<!-- 利用日（From / To） -->
						<div class="row g-3 mb-3">
							<div class="col-md-6">
								<label for="b" class="form-label">利用日（From）</label>
								<input type="date" id="b" name="startDate" value=""
									class="form-control">
								<c:if test="${not empty error }">
									<span class="error"><c:out value="${error.startDate }"/></span>
								</c:if>
							</div>
							<div class="col-md-6">
								<label for="c" class="form-label">利用日（To）</label>
								<input type="date" id="c" name="endDate" value=""
									class="form-control">
								<c:if test="${not empty error }">
									<span class="error"><c:out value="${error.endDate }"/></span>
								</c:if>
							</div>
						</div>

						<c:if test="${not empty error }">
							<span class="error mb-3"><c:out value="${error.orderDate }"/></span>
						</c:if>

						<!-- 予約者 -->
						<div class="mb-4">
							<label for="a" class="form-label">予約者</label>
							<select name="account_id" id="a" class="form-select">
								<!-- 一覧全体を見れるようにすべきかどうか！ -->
								<!-- 初期値をログインした人になってほしい！ -->
								<option value="${sessionScope.loginAccount.accountId}">
									<c:out value="${sessionScope.loginAccount.name}" />
								</option>

								<!-- 全件確認を出来たほうが絶対に良いので、指定なしも入れる！ -->
								<option value="0">指定なし</option>
								<c:forEach var="account" items="${accountList}">
									<option value="${account.accountId}">
										<c:out value="${account.name }" />
									</option>
								</c:forEach>
							</select>
						</div>

						<!-- ボタン -->
						<div class="d-flex gap-2">
							<button type="submit" class="btn btn-primary px-4 py-2">
								<i class="bi bi-search"></i>検索
							</button>
							<!-- type="reset"にするだけで、記載している内容がすべてクリアされる！ -->
							<button type="reset" class="btn btn-ghost px-3 py-2">
								<i class="bi bi-eraser"></i>クリア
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