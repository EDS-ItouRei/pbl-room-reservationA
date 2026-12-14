package servlet;

import java.io.IOException;
import java.sql.SQLException;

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
import service.AccountService;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	private DataSource dataSource;

	@Override
	public void init() throws ServletException {
		try {
			// 空欄にはTomcatに登録したJNDI名を入れる
			dataSource = (DataSource) new InitialContext().lookup("java:comp/env/jdbc/meetingRoomDb");
		} catch (NamingException e) {
			throw new ServletException("該当するデータベースがありません！", e);
		}
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session != null && session.getAttribute("loginAccount") != null) {
			response.sendRedirect(request.getContextPath() + "/dashboard");
			return;
		}

		request.getRequestDispatcher("/WEB-INF/views/C0010login.jsp")
				.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		String mail = request.getParameter("mail");
		String password = request.getParameter("password");

		// メールアドレス未入力チェック
		if (mail == null || mail.isBlank()) {
			request.setAttribute("errorMessage", "メールアドレスを入力してください。");
			request.getRequestDispatcher("/WEB-INF/views/C0010login.jsp")
					.forward(request, response);
			return;
		}

		// メールアドレス形式チェック
		if (!mail.matches("^[^@\\s]+@[^@.\\s]+\\.[^@.\\s]+$")) {
			request.setAttribute("errorMessage", "メールアドレスを正しく入力してください。");
			request.getRequestDispatcher("/WEB-INF/views/C0010login.jsp")
					.forward(request, response);
			return;
		}

		// パスワード未入力チェック
		if (password == null || password.isBlank()) {
			request.setAttribute("errorPassword", "パスワードを入力してください。");
			request.getRequestDispatcher("/WEB-INF/views/C0010login.jsp")
					.forward(request, response);
			return;
		}

		try {
			//サービスクラスのインスタンス化を行う
			AccountService as = new AccountService(dataSource);

			// メールアドレスからアカウントを取得
			Account account = as.login(mail);

			//アカウントの存在チェック
			if (account == null) {
				request.setAttribute("errorMessage", "メールアドレスまたはパスワードが正しくありません。");
				request.getRequestDispatcher("/WEB-INF/views/C0010login.jsp")
						.forward(request, response);
				return;
			}

			//パスワード不一致
			if (!account.getPassword().equals(password)) {
				request.setAttribute("errorMessage", "メールアドレスまたはパスワードが正しくありません。");
				request.getRequestDispatcher("/WEB-INF/views/C0010login.jsp")
						.forward(request, response);
				return;
			}

			//ログイン成功
			HttpSession session = request.getSession();
			
			//パスワードを含まないアカウントを作成
			Account loginAccount = new Account(
					account.getAccountId(),
					account.getName(),
					account.getMail(),
					account.getRole()
					);

			session.setAttribute("loginAccount", loginAccount);

			response.sendRedirect(request.getContextPath() + "/dashboard");

		} catch (SQLException e) {
			throw new ServletException("ログイン処理中にデータベースエラーが発生しました", e);
		}

	}
}
