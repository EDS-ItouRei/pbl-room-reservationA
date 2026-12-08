<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>アカウント詳細編集確認</title>
</head>
<body>

<h1>アカウント詳細編集確認</h1>

<p>変更後のアカウント情報を確認します。内容に誤りがなければ「OK」を押して更新を確定してください。</p>

<label>氏名</label>
<c:out value="${sessionScope.editAccount.name}" />

<label>メールアドレス</label>
<c:out value="${sessionScope.editAccount.mail}"></c:out>

<label>ロール</label>

<c:choose>
	<c:when test="${sessionScope.editAccount.role == 1}">総務</c:when>
	<c:when test="${sessionScope.editAccount.role == 2}">一般</c:when>
	<c:when test="${sessionScope.editAccount.role == 99}">管理者</c:when>

</c:choose>

<!-- OK -->
<form action="${pageContext.request.contextPath}/accounts" method="post">

	<button type="submit" name="action" value="update">OK</button>

</form>

<!-- キャンセル -->
<form action="${pageContext.request.contextPath}/accounts"
      method="post">

    <button type="submit" name="action" value="editBack">キャンセル</button>

</form>

</body>
</html>