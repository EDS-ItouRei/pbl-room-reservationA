<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>予約検索結果</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-list-ul"></i>予約検索結果一覧</h1>
					<p class="sky-desc">検索条件に一致した予約の一覧です。「詳細」ボタンから、それぞれの予約内容を確認できます。「編集」「削除」は自分の予約にだけ表示されます（管理者はすべての予約に表示されます）。</p>
				</div>
			</div>

			<!-- ===== 右：検索結果 ===== -->
			<div class="col-lg-9">

				<c:if test="${not empty detailError}">
					<div class="alert alert-danger" role="alert">
						<i class="bi bi-exclamation-circle"></i><c:out value="${detailError}"/>
					</div>
				</c:if>

				<div class="glass">
					<c:choose>
						<c:when test="${not empty ReservationWithNames }">
							<div class="glass-head result-count">
								検索結果：<c:out value="${fn:length(ReservationWithNames)}" />件
							</div>
							<div class="table-responsive">
								<table class="table table-glass">
									<thead>
										<tr>
											<th>操作</th>
											<th>利用日</th>
											<th>時間</th>
											<th>会議室</th>
											<th>予約人数</th>
											<th>件名</th>
											<th>予約者</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="r" items="${ReservationWithNames}">
											<tr>
												<td>
													<div class="ops">
														<a class="btn btn-sm btn-outline-primary"
															href="${pageContext.request.contextPath}/reservations?action=detail&id=${r.reservationId}">
															<i class="bi bi-eye"></i>詳細
														</a>
														<c:if test="${sessionScope.loginAccount.role == 99 or r.accountId == sessionScope.loginAccount.accountId}">
															<a class="btn btn-sm btn-ghost"
																href="${pageContext.request.contextPath}/reservations?action=edit&id=${r.reservationId}">
																<i class="bi bi-pencil"></i>編集
															</a>
															<a class="btn btn-sm btn-outline-danger"
																href="${pageContext.request.contextPath}/reservations?action=delConfirm&id=${r.reservationId}">
																<i class="bi bi-trash3"></i>削除
															</a>
														</c:if>
													</div>
												</td>
												<td><c:out value="${fn:replace(r.reservationDate, '-', '/')}" /></td>
												<td><c:out value="${r.startTime }" />-<c:out value="${r.endTime }" /></td>
												<td><c:out value="${r.roomName}" /></td>
												<td><c:out value="${r.attendees }" />名</td>
												<td><c:out value="${r.purpose }" /></td>
												<td><c:out value="${r.name }" /></td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:when>
						<c:otherwise>
							<div class="glass-head result-count">検索結果：0件</div>
							<p class="empty-state mb-0">
								<c:out value="${errorMessage }" />
							</p>
						</c:otherwise>
					</c:choose>
				</div>

			</div>

		</div>
	</main>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>