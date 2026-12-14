<!--アカウント登録確認用webページ-->
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>アカウント登録確認</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-check-circle"></i>アカウント登録確認</h1>
					<p class="sky-desc">入力したアカウント情報を確認します。内容に誤りがなければ「OK」を押して登録を確定してください。</p>
				</div>
			</div>

			<!-- ===== 右：登録内容確認 ===== -->
			<div class="col-lg-9">
				<div class="glass">
					<form action="${pageContext.request.contextPath}/accounts"
						method="post" class="glass-body">

						<!-- パスワードは表示しない -->
						<dl class="detail">
							<dt>氏名</dt>
							<dd><c:out value="${sessionScope.newName}"/></dd>

							<dt>メールアドレス</dt>
							<dd><c:out value="${sessionScope.newMail}"/></dd>

							<dt>ロール</dt>
							<dd>
								<c:choose>
									<c:when test="${sessionScope.newRole == 1}">総務</c:when>
									<c:when test="${sessionScope.newRole == 2}">一般</c:when>
									<c:when test="${sessionScope.newRole == 99}">管理者</c:when>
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
