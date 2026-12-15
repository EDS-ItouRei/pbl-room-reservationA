<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<%-- Which menu item is active?
     Uses the Servlet path (/dashboard, /reservations, /accounts) + ?action= --%>
<c:set var="curPath" value="${requestScope['jakarta.servlet.forward.servlet_path']}" />
<c:if test="${empty curPath}">
  <c:set var="curPath" value="${pageContext.request.servletPath}" />
</c:if>
<c:set var="act" value="${param.action}" />

<c:set var="isManager"
       value="${sessionScope.loginAccount.role == 1 || sessionScope.loginAccount.role == 99}" />

<div class="app-topbar-wrap">
  <nav class="navbar navbar-expand-xl app-topbar glass">

    <a class="navbar-brand" href="${ctx}/dashboard">
      <i class="bi bi-calendar-check"></i>会議室予約システム
    </a>

    <button class="navbar-toggler" type="button"
            data-bs-toggle="collapse" data-bs-target="#appNav"
            aria-controls="appNav" aria-expanded="false" aria-label="メニュー">
      <i class="bi bi-list"></i>
    </button>

    <div class="collapse navbar-collapse" id="appNav">
      <ul class="navbar-nav me-auto">
        <li class="nav-item">
          <a class="nav-link ${curPath == '/dashboard' ? 'active' : ''}"
             href="${ctx}/dashboard">
            <i class="bi bi-speedometer2"></i>ダッシュボード
          </a>
        </li>
        <%-- 予約登録: /reservations?action=new --%>
        <li class="nav-item">
          <a class="nav-link ${curPath == '/reservations' && fn:startsWith(act, 'new') ? 'active' : ''}"
             href="${ctx}/reservations?action=new">
            <i class="bi bi-calendar-plus"></i>予約登録
          </a>
        </li>
        <%-- 予約検索: any other /reservations action (search, result, detail, edit, delete...) --%>
        <li class="nav-item">
          <a class="nav-link ${curPath == '/reservations' && !fn:startsWith(act, 'new') ? 'active' : ''}"
             href="${ctx}/reservations?action=search">
            <i class="bi bi-search"></i>予約検索
          </a>
        </li>
        <c:if test="${isManager}">
          <li class="nav-item">
            <a class="nav-link ${curPath == '/accounts' && fn:startsWith(act, 'new') ? 'active' : ''}"
               href="${ctx}/accounts?action=new">
              <i class="bi bi-person-plus"></i>アカウント登録
            </a>
          </li>
          <li class="nav-item">
            <a class="nav-link ${curPath == '/accounts' && !fn:startsWith(act, 'new') ? 'active' : ''}"
               href="${ctx}/accounts?action=search">
              <i class="bi bi-people"></i>アカウント検索
            </a>
          </li>
        </c:if>
      </ul>

      <%-- ログイン中のロール + ログアウト（右端） --%>
      <div class="app-user d-flex align-items-center gap-2">
              <c:choose>
          <c:when test="${sessionScope.loginAccount.role == 99}">
            <span class="role-badge role-admin" tabindex="0"
                  aria-label="ログイン中のロール：管理者アカウント">
              <i class="bi bi-shield-check" aria-hidden="true"></i><span class="role-text">管理者アカウント</span>
            </span>
          </c:when>
          <c:when test="${sessionScope.loginAccount.role == 1}">
            <span class="role-badge" tabindex="0"
                  aria-label="ログイン中のロール：総務アカウント">
              <i class="bi bi-briefcase" aria-hidden="true"></i><span class="role-text">総務アカウント</span>
            </span>
          </c:when>
        </c:choose>

        <form action="${ctx}/logout" method="get" class="m-0">
          <button type="submit" class="btn btn-logout">
            <i class="bi bi-box-arrow-right"></i>ログアウト
          </button>
        </form>
      </div>
    </div>

  </nav>
</div>