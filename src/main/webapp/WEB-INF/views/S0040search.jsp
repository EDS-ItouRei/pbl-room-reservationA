<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>アカウント検索</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-search"></i>アカウント検索</h1>
					<p class="sky-desc">氏名・メールアドレス・ロールなどの条件を指定して、登録済みのアカウントを検索します。</p>
				</div>
			</div>

			<!-- ===== 右：検索フォーム ===== -->
			<div class="col-lg-9">
				<div class="glass">
					<form action="${pageContext.request.contextPath}/accounts"
						method="get" class="glass-body">
						<input type="hidden" name="action" value="list">

						<!-- 氏名（部分一致） -->
						<div class="mb-3">
							<label for="a" class="form-label">氏名（部分一致）</label>
							<input type="text" name="account_name" id="a" value=""
								class="form-control">
						</div>

						<!-- メールアドレス -->
						<div class="mb-3">
							<label for="b" class="form-label">メールアドレス</label>
							<input type="text" name="account_mail" value="" id="b"
								class="form-control">
						</div>

						<!-- ロール -->
						<div class="mb-4">
							<label for="c" class="form-label">ロール</label>
							<select name="role" id="c" class="form-select">
								<option value="0">指定なし</option>
								<option value="1">総務</option>
								<option value="2">一般</option>
								<option value="99">管理者</option>
							</select>
						</div>

						<!-- ボタン -->
						<div class="d-flex gap-2">
							<button type="submit" class="btn btn-primary px-4 py-2">
								<i class="bi bi-search"></i>検索
							</button>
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