<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>ダッシュボード</title>
	<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
	<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<%-- 表示用：姓（「山田 太郎」→「山田」）と本日の日付 --%>
	<c:set var="fullName" value="${sessionScope.loginAccount.name}" />
	<c:choose>
		<c:when test="${fn:contains(fullName, ' ')}">
			<c:set var="familyName" value="${fn:substringBefore(fullName, ' ')}" />
		</c:when>
		<c:when test="${fn:contains(fullName, '　')}">
			<c:set var="familyName" value="${fn:substringBefore(fullName, '　')}" />
		</c:when>
		<c:otherwise>
			<c:set var="familyName" value="${fullName}" />
		</c:otherwise>
	</c:choose>
	<jsp:useBean id="now" class="java.util.Date" />
	<fmt:setLocale value="ja_JP" />

	<main class="app-page mx-auto w-100">

		<%-- ===== 挨拶・日付・天気 ===== --%>
		<div class="dash-head">
			<div>
				<%-- 挨拶は sky.js が時間帯に合わせて書き換えます --%>
				<h1 class="sky-title" data-greeting data-name="${fn:escapeXml(familyName)}">
					ダッシュボード
				</h1>
				<p class="sky-desc">
					<fmt:formatDate value="${now}" pattern="yyyy年M月d日（E）" timeZone="Asia/Tokyo" />
					&emsp;
					<c:out value="${sessionScope.loginAccount.name}" /> さん<c:choose>
						<c:when test="${sessionScope.loginAccount.role == 1}">（総務）</c:when>
						<c:when test="${sessionScope.loginAccount.role == 2}">（一般）</c:when>
						<c:when test="${sessionScope.loginAccount.role == 99}">（管理者）</c:when>
					</c:choose>
				</p>
			</div>

			<%-- 天気：sky.js が取得して表示（失敗時は非表示） --%>
			<div class="weather glass d-none" id="weather">
				<span>東京</span>
				<i class="bi w-icon" id="wIcon"></i>
				<span class="w-temp" id="wTemp">--°C</span>
				<span class="w-sep">・</span>
				<span class="w-hl" id="wHL">↑--° ↓--°</span>
			</div>
		</div>

		<div class="row g-4">

			<%-- ===== 自分の今後の予約 ===== --%>
			<div class="col-lg-8">
				<div class="glass">
					<div class="glass-head"><i class="bi bi-list-ul"></i>自分の今後の予約</div>

					<c:choose>
						<c:when test="${not empty c0020List }">
							<div class="table-responsive">
								<table class="table table-glass">
									<thead>
										<tr>
											<th>利用日</th>
											<th>時間</th>
											<th>会議室</th>
											<th>件名</th>
											<th>操作</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="c" items="${c0020List}">
											<tr>
												<td><c:out value="${c.reservationDate }" /></td>
												<td><c:out value="${c.startTime }" />-<c:out value="${c.endTime }" /></td>
												<td><c:out value="${c.roomName }" /></td>
												<td><c:out value="${c.purpose }" /></td>
												<td>
													<!-- 予約の詳細 -->
													<a class="btn btn-sm btn-outline-primary"
														href="${pageContext.request.contextPath}/reservations?action=detail&id=${c.reservationId}">
														<i class="bi bi-eye"></i>詳細
													</a>
												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:when>
						<c:otherwise>
							<p class="empty-state mb-0">
								<c:out value="${schedule}" />
							</p>
						</c:otherwise>
					</c:choose>
				</div>
			</div>

			<%-- ===== メニュー ===== --%>
			<div class="col-lg-4">
				<div class="glass">
					<div class="glass-head"><i class="bi bi-grid"></i>メニュー</div>
					<div class="glass-body menu-btns" style="padding:20px;">

						<!-- S0010へ -->
						<a class="btn btn-primary"
							href="${pageContext.request.contextPath}/reservations?action=new">
							<i class="bi bi-calendar-plus"></i>予約登録
						</a>

						<!-- S0020へ -->
						<a class="btn btn-outline-primary"
							href="${pageContext.request.contextPath}/reservations?action=search">
							<i class="bi bi-search"></i>予約検索
						</a>

						<!-- S0030 / S0040へ -->
						<!-- 要件定義上、アカウント管理は総務・管理者のみが行えるようになる！ -->
						<c:if test="${loginAccount.role == 1 || loginAccount.role == 99 }">
							<a class="btn btn-ghost"
								href="${pageContext.request.contextPath}/accounts?action=new">
								<i class="bi bi-person-plus"></i>アカウント登録
							</a>
							<a class="btn btn-ghost"
								href="${pageContext.request.contextPath}/accounts?action=search">
								<i class="bi bi-people"></i>アカウント検索
							</a>
							<p class="menu-note">アカウント管理の導線は、総務・管理者のみに表示します。</p>
						</c:if>

					</div>
				</div>
			</div>

		</div>
	</main>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
