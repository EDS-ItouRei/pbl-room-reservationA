<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>アカウント詳細編集</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<%-- S0043キャンセル時は backAccount、それ以外は account を表示 --%>
	<c:set var="acc" value="${not empty backAccount ? backAccount : account}" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-pencil"></i>アカウント詳細編集</h1>
					<p class="sky-desc">アカウント情報を編集します。パスワードは入力した場合のみ変更されます。</p>
				</div>
			</div>

			<!-- ===== 右：編集フォーム ===== -->
			<div class="col-lg-9">

				<c:if test="${not empty errormessage}">
					<div class="alert alert-danger" role="alert">
						<i class="bi bi-exclamation-circle"></i><c:out value="${errormessage}" />
					</div>
				</c:if>

				<div class="glass">
					<form action="${pageContext.request.contextPath}/accounts"
						method="post" class="glass-body">
						<input type="hidden" name="action" value="editConfirm">

						<!-- 氏名 -->
						<div class="mb-3">
							<label for="name" class="form-label">氏名<span class="req">*</span></label>
							<input type="text" id="name" name="name" class="form-control"
								value="<c:out value='${acc.name}'/>">
						</div>

						<!-- メールアドレス -->
						<div class="mb-3">
							<label for="mail" class="form-label">メールアドレス<span class="req">*</span></label>
							<input type="text" id="mail" name="mail" class="form-control"
								value="<c:out value='${acc.mail}'/>">
						</div>

						<%-- パスワードは常に空欄で表示 --%>
						<div class="row g-3 mb-3">
							<div class="col-md-6">
								<label for="password" class="form-label">パスワード（変更する場合のみ）</label>
								<input type="password" id="password" name="password"
									class="form-control" placeholder="空欄の場合は変更なし">
							</div>
							<div class="col-md-6">
								<label for="passwordConfirm" class="form-label">パスワード（確認）</label>
								<input type="password" id="passwordConfirm" name="passwordConfirm"
									class="form-control">
							</div>
						</div>

						<!-- ロール -->
						<div class="mb-4">
							<label for="role" class="form-label">ロール<span class="req">*</span></label>
							<select name="role" id="role" class="form-select">
								<option value="2" ${acc.role == 2 ? 'selected' : ''}>一般</option>
								<option value="1" ${acc.role == 1 ? 'selected' : ''}>総務</option>
								<%-- 管理者：操作者が管理者、または変更前が管理者の場合のみ表示 --%>
								<c:if test="${loginAccount.role == 99 || beforeRole == 99}">
									<option value="99" ${acc.role == 99 ? 'selected' : ''}>管理者</option>
								</c:if>
							</select>
							<div class="form-text">総務が総務・一般のアカウントを編集する場合、選択肢は「総務」「一般」だけになる（管理者への昇格はできない）。変更前が管理者のアカウントでは現在値として「管理者」も表示され、総務・一般への降格を選べる。管理者が0人になる変更はできない。</div>
						</div>

						<!-- ボタン -->
						<div class="d-flex gap-2">
							<button type="submit" class="btn btn-primary px-4 py-2">
								<i class="bi bi-check2"></i>更新
							</button>
							<a class="btn btn-ghost px-3 py-2"
								href="${pageContext.request.contextPath}/accounts?action=list">
								<i class="bi bi-x-lg"></i>キャンセル
							</a>
						</div>

					</form>
				</div>
			</div>

		</div>
	</main>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>