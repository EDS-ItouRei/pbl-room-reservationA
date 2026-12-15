package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.Account;
import model.ReservationWithNames;
import service.ReservationService;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

	private DataSource dataSource;

	public void init() throws ServletException {
		try {
			dataSource = (DataSource) new InitialContext().lookup("java:comp/env/jdbc/meetingRoomDb");
		} catch (NamingException e) {
			throw new ServletException("該当するページがありません。", e);
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//[NumberPointerException500]を防ぐため！
		//既にsessionがあるなら、それを使い、ないなら新しくsessionを作成するという事！
		HttpSession session = request.getSession(false);
		Account loginUser = (session != null) ? (Account) session.getAttribute("loginAccount") : null;
		if (loginUser == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return;
		}

		//消さなくてもエラーにはなりませんが、if (loginUser == null) { ... } のリダイレクト処理は消してスッキリさせるのが一般的です。
		//ただし、その下にある loginUser.getAccountId() を使うために、セッションから loginUser を取り出す2行だけは残す必要があります。

		try {
			//サービスクラスの呼び出し
			ReservationService reservationService = new ReservationService(dataSource);

			//引数の取り込みを行う!(Sessionで取得したloginUserを取得しなければならない！
			int accountId = loginUser.getAccountId();

			//	リスト型で変換して、戻り値を渡す！
			List<ReservationWithNames> c0020List = reservationService.getUpcomingReservations(accountId);

			//System.out.println("取得した件数：" + c0020List.size() + " / ログインID：" + accountId);

			if (c0020List == null || c0020List.isEmpty()) {
				request.setAttribute("schedule", "現在、今後の予約はありません。");
			} else {
				request.setAttribute("c0020List", c0020List);
			}

			request.getRequestDispatcher("/WEB-INF/views/C0020dashboard.jsp").forward(request, response);

		} catch (SQLException e) {

			throw new ServletException(e);
		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

}
