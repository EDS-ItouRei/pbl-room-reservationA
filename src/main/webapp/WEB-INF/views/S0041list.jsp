<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>アカウント検索結果</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-list-ul"></i>アカウント検索結果一覧</h1>
					<p class="sky-desc">検索条件に一致したアカウントの一覧です。「編集」「削除」ボタンから、それぞれの操作を行えます。ログイン中の自分自身（<c:out value="${loginAccount.name}" />）の行には「削除」を表示しません。</p>
				</div>
			</div>

			<!-- ===== 右：検索結果 ===== -->
			<div class="col-lg-9">

				<c:if test="${not empty errormessage}">
					<div class="alert alert-danger" role="alert">
						<i class="bi bi-exclamation-circle"></i><c:out value="${errormessage }"/>
					</div>
				</c:if>

				<div class="glass">
					<c:choose>
						<c:when test="${not empty accountList }">
							<div class="glass-head result-count">
								検索結果：<c:out value="${fn:length(accountList)}" />件
							</div>
							<div class="table-responsive">
								<table class="table table-glass">
									<thead>
										<tr>
											<th>操作</th>
											<th>アカウントID</th>
											<th>氏名</th>
											<th>メールアドレス</th>
											<th>ロール</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="a" items="${accountList }">
											<tr>
												<td>
													<div class="ops">
														<a class="btn btn-sm btn-ghost"
															href="${pageContext.request.contextPath}/accounts?action=edit&id=${a.accountId}">
															<i class="bi bi-pencil"></i>編集
														</a>
														<c:if test="${loginAccount.accountId != a.accountId }">
															<a class="btn btn-sm btn-outline-danger"
																href="${pageContext.request.contextPath}/accounts?action=delConfirm&id=${a.accountId}">
																<i class="bi bi-trash3"></i>削除
															</a>
														</c:if>
													</div>
												</td>
												<td><c:out value="${a.accountId }" /></td>
												<td><c:out value="${a.name }" /></td>
												<td><c:out value="${a.mail }" /></td>
												<td>
													<c:choose>
														<c:when test="${a.role == 1 }">総務</c:when>
														<c:when test="${a.role == 2 }">一般</c:when>
														<c:when test="${a.role == 99 }">管理者</c:when>
													</c:choose>
												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</c:when>
						<c:otherwise>
							<div class="glass-head result-count">検索結果：0件</div>
							<p class="empty-state mb-0">
								<c:out value="${errorMessage}" />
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