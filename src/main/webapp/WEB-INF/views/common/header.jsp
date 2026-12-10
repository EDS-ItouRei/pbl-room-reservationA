<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<header class="app-header">
  <div class="container">

    <%-- Row 1: system name (left) / user + logout (right) --%>
    <div class="app-header-top">
      <h2 class="app-brand">会議室予約システム</h2>

      <div class="app-user-area">
        <span class="app-user">
          <c:out value="${sessionScope.loginAccount.name}" /> さん
          <c:choose>
            <c:when test="${sessionScope.loginAccount.role == 1}">
              <span class="app-role-badge">総務</span>
            </c:when>
            <c:when test="${sessionScope.loginAccount.role == 2}">
              <span class="app-role-badge">一般</span>
            </c:when>
            <c:when test="${sessionScope.loginAccount.role == 99}">
              <span class="app-role-badge">管理者</span>
            </c:when>
          </c:choose>
        </span>

        <form action="${pageContext.request.contextPath}/logout"
              method="get" class="m-0">
          <button type="submit" class="btn btn-secondary btn-sm">ログアウト</button>
        </form>
      </div>
    </div>

    <%-- Row 2: navigation buttons --%>
    <nav class="app-nav">
      <a class="app-nav-btn" href="${pageContext.request.contextPath}/dashboard">
        ホーム
      </a>
      <a class="app-nav-btn" href="${pageContext.request.contextPath}/reservations?action=new">
        予約登録
      </a>
      <a class="app-nav-btn" href="${pageContext.request.contextPath}/reservations?action=search">
        予約検索
      </a>
      <c:if test="${sessionScope.loginAccount.role == 1 ||
                   sessionScope.loginAccount.role == 99}">
        <span class="app-nav-sep"></span>
        <a class="app-nav-btn" href="${pageContext.request.contextPath}/accounts?action=new">
          アカウント登録
        </a>
        <a class="app-nav-btn" href="${pageContext.request.contextPath}/accounts?action=search">
          アカウント検索
        </a>
      </c:if>
    </nav>

  </div>
</header>