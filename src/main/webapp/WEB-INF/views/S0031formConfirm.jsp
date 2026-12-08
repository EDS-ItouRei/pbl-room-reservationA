<!--アカウント登録確認用webページ-->
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <title>アカウント登録確認</title>
</head>
<body>
  <h1>アカウント登録確認</h1>

  <p>以下の内容で登録します。よろしいですか？</p>

  <!-- 登録内容（パスワードは表示しない） -->
  <table>
    <tr>
      <th>氏名</th>
      <td>${fn:escapeXml(sessionScope.newName)}</td>
    </tr>
    <tr>
      <th>メールアドレス</th>
      <td>${fn:escapeXml(sessionScope.newMail)}</td>
    </tr>
    <tr>
      <th>ロール</th>
      <td>
        <c:choose>
          <c:when test="${sessionScope.newRole == 1}">総務</c:when>
          <c:when test="${sessionScope.newRole == 2}">一般</c:when>
          <c:when test="${sessionScope.newRole == 99}">管理者</c:when>
        </c:choose>
      </td>
    </tr>
  </table>

  <!-- OK・キャンセル（どちらもAccountServletのdoPost()へ送る） -->
  <form action="${pageContext.request.contextPath}/accounts" method="post">
    <button type="submit" name="action" value="insert">OK</button>
    <button type="submit" name="action" value="newBack">キャンセル</button>
  </form>
</body>
</html>