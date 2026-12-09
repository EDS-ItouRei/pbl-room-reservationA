<!--アカウント登録用webページ-->
<%@ page language="java" contentType="text/html; charset=UTF-8"
<<<<<<< HEAD
	pageEncoding="UTF-8"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
=======
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">
>>>>>>> 0e9ac7f38b0d8f5f13144005c46b19c2cee13f2c
<head>
  <meta charset="UTF-8">
  <title>アカウント登録</title>
  <style>.error { color: red; }</style>
</head>
<body>
  <%-- ★変更：見出しと説明文 --%>
  <h1 class="page-title">アカウント登録</h1>
  <p class="page-description">社員の氏名・メールアドレス・ロールなどを入力して、新しいアカウントを登録します。</p>

  <form action="${pageContext.request.contextPath}/accounts" method="post">

    <!-- 氏名 -->
    <p>
      <label for="name">氏名：</label>
      <input type="text" id="name" name="name" maxlength="20"
             value="<c:out value='${name}'/>" >
      <c:if test="${not empty errors.name}">
        <span class="error"><c:out value="${errors.name}"/></span>
      </c:if>
    </p>

    <!-- メールアドレス -->
    <p>
      <label for="mail">メールアドレス：</label>
      <input type="email" id="mail" name="mail" maxlength="100"
             value="<c:out value='${mail}'/>" >
      <c:if test="${not empty errors.mail}">
        <span class="error"><c:out value="${errors.mail}"/></span>
      </c:if>
    </p>

    <!-- パスワード（値は復元しない＝空欄） -->
    <p>
      <label for="password">パスワード：</label>
      <input type="password" id="password" name="password" maxlength="30">
      <c:if test="${not empty errors.password}">
        <span class="error"><c:out value="${errors.password}"/></span>
      </c:if>
    </p>

    <!-- パスワード確認（値は復元しない） -->
    <p>
      <label for="passwordConfirm">パスワード（確認）：</label>
      <input type="password" id="passwordConfirm" name="passwordConfirm" maxlength="30">
      <c:if test="${not empty errors.passwordConfirm}">
        <span class="error"><c:out value="${errors.passwordConfirm}"/></span>
      </c:if>
    </p>

<<<<<<< HEAD
		<!-- パスワード -->
		<p>
			<label for="password">パスワード：</label> <input type="password"
				id="password" name="password" maxlength="30" required> <span
				class="error">${errors.password}</span>
		</p>

		<!-- パスワード確認 -->
		<p>
			<label for="passwordConfirm">パスワード（確認）：</label> <input
				type="password" id="passwordConfirm" name="passwordConfirm"
				maxlength="30" required> <span class="error">${errors.passwordConfirm}</span>
		</p>

		<!-- ロール -->
		<p>
			<label for="role">ロール：</label> <select id="role" name="role" required>
				<option value="">選択してください</option>
				<option value="1" ${role == '1'  ? 'selected' : ''}>総務</option>
				<option value="2" ${role == '2'  ? 'selected' : ''}>一般</option>
				<option value="99" ${role == '99' ? 'selected' : ''}>管理者</option>
			</select> <span class="error">${errors.role}</span>
		</p>

		<!-- 登録ボタン -->
		<p>
			<button type="submit" name="action" value="newConfirm">確認</button>
		</p>

	</form>
=======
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
>>>>>>> 0e9ac7f38b0d8f5f13144005c46b19c2cee13f2c

    <p>
      <button type="submit" name="action" value="newConfirm">確認</button>
    </p>
  </form>
</body>
</html>