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
   <%-- 見出しと説明文 --%>
  <h1 class="page-title">アカウント登録確認</h1>
  <p class="page-description">入力したアカウント情報を確認します。内容に誤りがなければ「OK」を押して登録を確定してください。</p>

  <!-- パスワードは表示しない -->
  <table>
    <tr>
      <th>氏名</th>
      <td><c:out value="${sessionScope.newName}"/></td>
    </tr>
    <tr>
      <th>メールアドレス</th>
      <td><c:out value="${sessionScope.newMail}"/></td>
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

  <form action="${pageContext.request.contextPath}/accounts" method="post">
    <button type="submit" name="action" value="insert">登録する</button>
    <button type="submit" name="action" value="newBack">キャンセル</button>
  </form>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>