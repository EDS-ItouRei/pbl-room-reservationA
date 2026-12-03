package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.getRequestDispatcher("/WEB-INF/views/C0010login.jsp")
				.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		// メールアドレス未入力チェック
		if (email == null || email.isBlank()) {

			request.setAttribute(
					"errorMessage",
					"メールアドレスを入力してください。");

			request.getRequestDispatcher("/WEB-INF/views/C0010login.jsp")
					.forward(request, response);

			return;
		}

		// メールアドレス形式チェック
		if (!email.contains("@")) {

			request.setAttribute(
					"errorMessage",
					"メールアドレスを正しく入力してください。");

			request.getRequestDispatcher("/WEB-INF/views/C0010login.jsp")
					.forward(request, response);

			return;
		}

		// パスワード未入力チェック
		if (password == null || password.isBlank()) {

			request.setAttribute(
					"errorPassword",
					"パスワードを入力してください。");

			request.getRequestDispatcher("/WEB-INF/views/C0010login.jsp")
					.forward(request, response);

			return;
		}

		// この後にServiceを呼び出して
		// メールアドレス・パスワードを確認する処理を追加する
	}
}


