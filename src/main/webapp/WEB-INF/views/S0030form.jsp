<!--アカウント登録用webページ-->
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>アカウント登録</title>
<style>
.error {
	color: red;
}
</style>
</head>
<body>
	<%-- ★変更：見出しと説明文 --%>
	<h1 class="page-title">アカウント登録</h1>
	<p class="page-description">社員の氏名・メールアドレス・ロールなどを入力して、新しいアカウントを登録します。</p>

	<form action="${pageContext.request.contextPath}/accounts"
		method="post">

		<!-- 氏名 -->
		<p>
			<label for="name">氏名：</label> <input type="text" id="name"
				name="name" maxlength="20" value="<c:out value='${name}'/>">
			<c:if test="${not empty errors.name}">
				<span class="error"><c:out value="${errors.name}" /></span>
			</c:if>
		</p>

		<!-- メールアドレス -->
		<p>
			<label for="mail">メールアドレス：</label> <input type="email" id="mail"
				name="mail" maxlength="100" value="<c:out value='${mail}'/>">
			<c:if test="${not empty errors.mail}">
				<span class="error"><c:out value="${errors.mail}" /></span>
			</c:if>
		</p>

		<!-- パスワード（値は復元しない＝空欄） -->
		<p>
			<label for="password">パスワード：</label> <input type="password"
				id="password" name="password" maxlength="30">
			<c:if test="${not empty errors.password}">
				<span class="error"><c:out value="${errors.password}" /></span>
			</c:if>
		</p>

<<<<<<< HEAD
    <!-- パスワード確認（値は復元しない） -->
    <p>
      <label for="passwordConfirm">パスワード（確認）：</label>
      <input type="password" id="passwordConfirm" name="passwordConfirm" maxlength="30">
      <c:if test="${not empty errors.passwordConfirm}">
        <span class="error"><c:out value="${errors.passwordConfirm}"/></span>
      </c:if>
    </p>
    
    <!-- ロール（戻ってきた値と同じ選択肢に selected を付ける） -->
    <p>
      <label for="role">ロール：</label>
      <select id="role" name="role">
        <option value="">選択してください</option>
        <option value="1"  <c:if test="${role == '1'}">selected</c:if>>総務</option>
        <option value="2"  <c:if test="${role == '2'}">selected</c:if>>一般</option>
        <option value="99" <c:if test="${role == '99'}">selected</c:if>>管理者</option>
      </select>
      <c:if test="${not empty errors.role}">
        <span class="error"><c:out value="${errors.role}"/></span>
      </c:if>
    </p>
=======
		<!-- パスワード確認（値は復元しない） -->
		<p>
			<label for="passwordConfirm">パスワード（確認）：</label> <input
				type="password" id="passwordConfirm" name="passwordConfirm"
				maxlength="30">
			<c:if test="${not empty errors.passwordConfirm}">
				<span class="error"><c:out value="${errors.passwordConfirm}" /></span>
			</c:if>
		</p>

		<!-- ロール（戻ってきた値と同じ選択肢に selected を付ける） -->
		<p>
			<label for="role">ロール：</label> <select id="role" name="role">
				<option value="">選択してください</option>
				<option value="1" <c:if test="${role == '1'}">selected</c:if>>総務</option>
				<option value="2" <c:if test="${role == '2'}">selected</c:if>>一般</option>
				<option value="99" <c:if test="${role == '99'}">selected</c:if>>管理者</option>
			</select>
			<c:if test="${not empty errors.role}">
				<span class="error"><c:out value="${errors.role}" /></span>
			</c:if>
		</p>
>>>>>>> 196974a66db986bb2900b5e68f44bdafcd3c9e6b

		<p>
			<button type="submit" name="action" value="newConfirm">確認</button>
		</p>
	</form>
</body>
</html>
コンテキスト メニューあり
