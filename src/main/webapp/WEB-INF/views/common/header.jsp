<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<header>
    <h2>会議室予約システム</h2>

    <p>
        <c:out value="${sessionScope.loginAccount.name}" /> さん

        <c:choose>
            <c:when test="${sessionScope.loginAccount.role == 1}">
                (総務)
            </c:when>
            <c:when test="${sessionScope.loginAccount.role == 2}">
                (一般)
            </c:when>
            <c:when test="${sessionScope.loginAccount.role == 99}">
                (管理者)
            </c:when>
        </c:choose>
    </p>

    <nav>
        <a href="${pageContext.request.contextPath}/dashboard">
            ホーム
        </a>
        |

        <a href="${pageContext.request.contextPath}/reservations?action=new">
            予約登録
        </a>
        |

        <a href="${pageContext.request.contextPath}/reservations?action=search">
            予約検索
        </a>

        <c:if test="${sessionScope.loginAccount.role == 1 ||
                      sessionScope.loginAccount.role == 99}">

            |
            <a href="${pageContext.request.contextPath}/accounts?action=new">
                アカウント登録
            </a>
            |

            <a href="${pageContext.request.contextPath}/accounts?action=search">
                アカウント検索
            </a>

        </c:if>

        |

        <form action="${pageContext.request.contextPath}/logout"
              method="get">
            <button type="submit">ログアウト</button>
        </form>
    </nav>

    <hr>
</header>