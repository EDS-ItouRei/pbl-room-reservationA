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

@WebServlet("/accounts")
public class AccountServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	//dataSourceの宣言
	private DataSource dataSource;

	//init()でDataSourceを取得する
	@Override
	public void init() throws ServletException {
		try {
			dataSource = (DataSource) new InitialContext().lookup("java:comp/env/jdbc/meetingRoomDb");
		} catch (NamingException e) {
			throw new ServletException("該当するデータベースが見つかりません！", e);
		}
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//総務・管理者以外はここで終了
		if (!canManageAccounts(request, response)) {
			return;
		}
		//actionを受け取る（無い場合は "" にしてNullPointerExceptionを防ぐ）
		String action = request.getParameter("action");
		if (action == null) {
			action = "";
		}
		switch (action) {
		// S0030 アカウント登録
		case "new" -> showNew(request, response);
		// S0040 アカウント検索条件入力
		case "search" -> showSearch(request, response);
		// S0041 アカウント検索結果一覧
		case "list" -> showList(request, response);
		// S0042 アカウント詳細編集
		case "edit" -> showEdit(request, response);
		// S0044 アカウント詳細削除確認
		case "delConfirm" -> showDelConfirm(request, response);
		// どのactionにも該当しない場合は検索画面へ
		default -> showSearch(request, response);
		}
	}

	//S0030 アカウント登録
	private void showNew(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		request.getRequestDispatcher("/WEB-INF/views/S0030form.jsp")
				.forward(request, response);
	}

	//S0040 アカウント検索条件入力
	private void showSearch(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/views/S0040search.jsp")
				.forward(request, response);
	}

	//S0041 アカウント検索結果一覧
	private void showList(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		request.getRequestDispatcher("/WEB-INF/views/S0041list.jsp")
				.forward(request, response);
	}

	//S0042 アカウント詳細編集（画面表示）
	private void showEdit(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		AccountService service = new AccountService(dataSource);

		// ① account_id の形式確認（数値以外・未指定 → S0041へ戻す）
		int accountId;
		try {
			accountId = Integer.parseInt(request.getParameter("id"));
		} catch (NumberFormatException e) {
			backToList(request, response);
			return;
		}

		// ② 対象アカウントの存在確認（削除済み等 → S0041へ戻す）
		Account account;
		try {
			account = service.findById(accountId);
		} catch (SQLException e) {
			throw new ServletException(e);
		}
		if (account == null) {
			backToList(request, response);
			return;
		}

		// ③ 編集対象をセッションに保存（S0043と共通の名前）
		HttpSession session = request.getSession();
		session.setAttribute("accountId", accountId);
		session.setAttribute("editAccount", account);
		session.removeAttribute("afterAccount"); // 前回の編集内容を消す

		// ④ S0042を表示
		request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
				.forward(request, response);
	}


	//S0044 アカウント詳細削除確認
	private void showDelConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		request.getRequestDispatcher("/WEB-INF/views/S0044deleteConfirm.jsp")
				.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//総務・管理者以外はここで終了
		if (!canManageAccounts(request, response)) {
			return;
		}
		request.setCharacterEncoding("UTF-8");
		//Postもactionを受け取る（無い場合は "" にする）
		String action = request.getParameter("action");
		if (action == null) {
			action = "";
		}
		switch (action) {
		// S0031 登録確認へ
		case "newConfirm" -> showNewConfirm(request, response);
		// S0031 OK（登録処理）
		case "insert" -> insert(request, response);
		// S0031 キャンセル（登録画面へ戻る）
		case "newBack" -> showNewBack(request, response);
		// S0043 編集確認へ
		case "editConfirm" -> showEditConfirm(request, response);
		// S0043 OK（更新処理）
		case "update" -> update(request, response);
		// S0043 キャンセル（編集画面へ戻る）
		case "editBack" -> showEditBack(request, response);
		// S0044 OK（削除処理）
		case "delete" -> delete(request, response);
		// どのactionにも該当しない場合はダッシュボードへ
		default -> response.sendRedirect(request.getContextPath() + "/dashboard");
		}
	}

	//S0031 アカウント登録確認
	private void showNewConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		request.getRequestDispatcher("/WEB-INF/views/S0031formConfirm.jsp")
				.forward(request, response);
	}

	//S0031 OK
	private void insert(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		response.sendRedirect(request.getContextPath() + "/dashboard");
	}

	//S0031 キャンセル
	private void showNewBack(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		request.getRequestDispatcher("/WEB-INF/views/S0030form.jsp")
				.forward(request, response);
	}

	//S0043 アカウント詳細編集確認
	private void showEditConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		// ① int accountId = (from session "accountId")
//	    Take it from the session, not the form, so a user can't change the hidden field
//	    and edit someone else's account.
	// ② read name, mail, role, password, passwordConfirm
	// ③ Account after = new Account(accountId, name, mail, password, role);
	// ④ Account login = (Account) session.getAttribute("loginAccount");
	// ⑤ String error = accountService.validateEdit(after, passwordConfirm, login.getRole());
	// ⑥ session.setAttribute("editAccount", after);   // the JSP redisplays it on error; S0043 uses it on success
	// ⑦ error != null → request.setAttribute("errormessage", error);
//	                   forward S0042edit.jsp; return
	// ⑧ no error → forward S0043editConfirm.jsp
		
		request.getRequestDispatcher("/WEB-INF/views/S0043editConfirm.jsp")
				.forward(request, response);
	}

	//S0043 OK
	private void update(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		response.sendRedirect(request.getContextPath() + "/dashboard");
	}

	//S0043 キャンセル
	private void showEditBack(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
				.forward(request, response);
	}

	//S0044 OK
	private void delete(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		response.sendRedirect(request.getContextPath() + "/dashboard");
	}
	
	//S0042〜S0044共通：対象アカウントが見つからない → S0041へ戻す
	private void backToList(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("errormessage",
				"指定されたアカウントが見つかりません。一覧から選び直してください。");
		request.getRequestDispatcher("/WEB-INF/views/S0041list.jsp")
				.forward(request, response);
	}
	
	//総務(1)・管理者(99)だけ使える。未ログインは /login、一般(2)は /dashboard へ
	private boolean canManageAccounts(HttpServletRequest request,
			HttpServletResponse response) throws IOException {
		HttpSession session = request.getSession(false);
		Account loginAccount = null;
		if (session != null) {
			loginAccount = (Account) session.getAttribute("loginAccount");
		}
		if (loginAccount == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return false;
		}
		if (loginAccount.getRole() == 2) { // TODO: Role の定数に置き換え
			response.sendRedirect(request.getContextPath() + "/dashboard");
			return false;
		}
		return true;
	}
}