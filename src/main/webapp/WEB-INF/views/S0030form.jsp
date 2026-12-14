<!--アカウント登録用webページ-->
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>アカウント登録</title>
<jsp:include page="/WEB-INF/views/common/head.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="app-page mx-auto w-100">
		<div class="row g-4">

			<!-- ===== 左：画面タイトル・説明 ===== -->
			<div class="col-lg-3">
				<div class="px-lg-3">
					<h1 class="sky-title"><i class="bi bi-person-plus"></i>アカウント登録</h1>
					<p class="sky-desc">社員の氏名・メールアドレス・ロールなどを入力して、新しいアカウントを登録します。</p>
				</div>
			</div>
			
			<!-- 追加内容 -->
<c:if test="${not empty errorMessage.common}">
<p style="color: red;"><c:out value="${errorMessage.common}"/></p>
</c:if>

			<!-- ===== 右：登録フォーム ===== -->
			<div class="col-lg-9">
				<div class="glass">
					<form action="${pageContext.request.contextPath}/accounts"
						method="post" class="glass-body">

						<!-- 氏名 -->
						<div class="mb-3">
							<label for="name" class="form-label">氏名<span class="req">*</span></label>
							<input type="text" id="name" name="name" maxlength="20"
								class="form-control" placeholder="山田太郎"
								value="<c:out value='${name}'/>">
							<c:if test="${not empty errors.name}">
								<span class="error"><c:out value="${errors.name}"/></span>
							</c:if>
						</div>

						<!-- メールアドレス -->
						<div class="mb-3">
							<label for="mail" class="form-label">メールアドレス<span class="req">*</span></label>
							<input type="email" id="mail" name="mail" maxlength="100"
								class="form-control" placeholder="taro.yamada@example.com"
								value="<c:out value='${mail}'/>">
							<c:if test="${not empty errors.mail}">
								<span class="error"><c:out value="${errors.mail}"/></span>
							</c:if>
						</div>

						<div class="row g-3 mb-3">
							<!-- パスワード（値は復元しない＝空欄） -->
							<div class="col-md-6">
								<label for="password" class="form-label">パスワード<span class="req">*</span></label>
								<input type="password" id="password" name="password" maxlength="30"
									class="form-control">
								<c:if test="${not empty errors.password}">
									<span class="error"><c:out value="${errors.password}"/></span>
								</c:if>
							</div>

							<!-- パスワード確認（値は復元しない） -->
							<div class="col-md-6">
								<label for="passwordConfirm" class="form-label">パスワード（確認）<span class="req">*</span></label>
								<input type="password" id="passwordConfirm" name="passwordConfirm" maxlength="30"
									class="form-control">
								<c:if test="${not empty errors.passwordConfirm}">
									<span class="error"><c:out value="${errors.passwordConfirm}"/></span>
								</c:if>
							</div>
						</div>

						<!-- ロール（戻ってきた値と同じ選択肢に selected を付ける） -->
						<div class="mb-4">
							<label for="role" class="form-label">ロール<span class="req">*</span></label>
							<select id="role" name="role" class="form-select">
								<option value="">選択してください</option>
								<option value="1"  <c:if test="${role == '1'}">selected</c:if>>総務</option>
								<option value="2"  <c:if test="${role == '2'}">selected</c:if>>一般</option>
								<option value="99" <c:if test="${role == '99'}">selected</c:if>>管理者</option>
							</select>
							<div class="form-text">総務・管理者にはアカウント管理メニューが表示されます。総務は新規登録時に限り管理者を作成できます。</div>
							<c:if test="${not empty errors.role}">
								<span class="error"><c:out value="${errors.role}"/></span>
							</c:if>
						</div>

						<!-- 登録ボタン -->
						<button type="submit" name="action" value="newConfirm"
							class="btn btn-primary px-4 py-2">
							<i class="bi bi-check2"></i>登録
						</button>

					</form>
				</div>
			</div>

		</div>
	</main>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>