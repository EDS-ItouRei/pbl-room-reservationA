<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="ja" data-sky-intro>
<head>
<meta charset="UTF-8">
<title>ログイン画面</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
	<main class="login-wrap">
		<div class="login-box">

			<h1 class="sky-title">
				<i class="bi bi-calendar-check"></i>会議室予約システム
			</h1>

			<div class="glass">
				<form method="post" action="login" class="glass-body">

					<div class="mb-4">
						<label for="mail" class="form-label">メールアドレス</label>
						<div class="input-group">
							<span class="input-group-text"><i class="bi bi-envelope"></i></span>
							<input type="email" name="mail" id="mail" maxlength="100"
								class="form-control" placeholder="taro.yamada@example.com">
						</div>
						<c:if test="${not empty errorMessage}">
							<p class="error mb-0">${errorMessage}</p>
						</c:if>
					</div>

					<div class="mb-4">
						<label for="password" class="form-label">パスワード</label>
						<div class="input-group">
							<span class="input-group-text"><i class="bi bi-lock"></i></span>
							<input type="password" name="password" id="password" maxlength="30"
								class="form-control" placeholder="半角英数字８～３０文字">
						</div>
						<c:if test="${not empty errorPassword}">
							<p class="error mb-0">${errorPassword}</p>
						</c:if>
					</div>

					<button type="submit" class="btn btn-primary w-100 py-2">
						<i class="bi bi-box-arrow-in-right"></i>ログイン
					</button>

				</form>
			</div>

		</div>
	</main>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>