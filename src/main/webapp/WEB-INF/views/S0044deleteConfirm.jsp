<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>アカウント削除確認</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-trash3"></i>アカウント削除確認</h1>
					<p class="sky-desc">このアカウントを削除します。削除すると元に戻せないため、内容をよく確認してください。管理者ロールのアカウント、予約を1件以上持つアカウント、ログイン中の自分自身のアカウントは削除できません。</p>
				</div>
			</div>

			<!-- ===== 右：警告 + 削除対象 ===== -->
			<div class="col-lg-9">

				<div class="warn-bar" role="alert">
					<i class="bi bi-exclamation-triangle-fill"></i>このアカウントを削除します。よろしいですか？
				</div>

				<!-- エラーメッセージ表示 -->
				<c:if test="${not empty errormessage}">
					<div class="alert alert-danger d-flex align-items-start" role="alert">
						<i class="bi bi-exclamation-circle mt-1"></i><span style="white-space: pre-line;"><c:out value="${errormessage}" /></span>
					</div>
				</c:if>

				<div class="glass">
					<div class="glass-body">

						<dl class="detail">
							<dt>氏名</dt>
							<dd><c:out value="${account.name}" /></dd>

							<dt>メールアドレス</dt>
							<dd><c:out value="${account.mail}" /></dd>

							<dt>ロール</dt>
							<dd>
								<c:choose>
									<c:when test="${account.role == 1}">総務</c:when>
									<c:when test="${account.role == 2}">一般</c:when>
									<c:when test="${account.role == 99}">管理者</c:when>
								</c:choose>
							</dd>
						</dl>

						<!-- ボタン -->
						<div class="d-flex flex-wrap gap-2 pt-4" style="border-top:1px solid var(--glass-line);">
							<!-- 削除確定 -->
							<form action="${pageContext.request.contextPath}/accounts"
								method="post" class="m-0">
								<input type="hidden" name="action" value="delete">
								<input type="hidden" name="id" value="${account.accountId}">
								<!-- エラーがあった場合、OKボタンを無効化 -->
								<button type="submit" class="btn btn-danger px-4 py-2"
									${not empty errormessage ? 'disabled="disabled"' : ''}>
									<i class="bi bi-trash3"></i>削除する
								</button>
							</form>
							<!-- キャンセル -->
							<a class="btn btn-ghost px-3 py-2"
								href="${pageContext.request.contextPath}/accounts?action=list">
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
