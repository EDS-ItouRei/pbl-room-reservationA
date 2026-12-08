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

	//S0042 アカウント詳細編集
	private void showEdit(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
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
		request.getRequestDispatcher("/WEB-INF/views/S0043editConfirm.jsp")
				.forward(request, response);
	}

	//S0043 OK
	private void update(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		
		if (session == null) {
		    response.sendRedirect(request.getContextPath() + "/login");
		    return;
		}
		
		//確認用セッション取り出し
		Account afterAccount = (Account) session.getAttribute("editAccount");
		
		
		//確認用アカウントの存在を確認
		if(afterAccount==null) {
			request.setAttribute("errormessage", "操作をやり直してください。");
			request.getRequestDispatcher("/WEB-INF/views/S0041list.jsp")
				.forward(request, response);
			
			return;
		}
		
		try {
			AccountService as = new AccountService(dataSource);
			
			//DBから編集対象のアカウントを取得
			Account beforeAccount = as.findById(afterAccount.getAccountId());
			
			//対象アカウントが存在するか
			if(beforeAccount == null) {
				request.setAttribute("errormessage", "指定されたアカウントが見つかりません。");
				
				request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
					.forward(request, response);
			
				return;
			}
			
			int afterRole = afterAccount.getRole();
			
			//ロールの確認
			if(afterRole != 1 && afterRole != 2 && afterRole != 99) {
				request.setAttribute("errormessage", "ロールを正しく選択してください。");
				
				request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
					.forward(request, response);
		
				return;
			}
			//総務の管理者への変更を制限
			Account loginAccount = (Account) session.getAttribute("loginAccount");
			
			if(loginAccount.getRole()== 1 && beforeAccount.getRole()!= 99 && afterAccount.getRole() == 99) {
				request.setAttribute("errormessage", "総務は管理者への昇格はできません。");
				
				request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
					.forward(request, response);
		
				return;
			}
			//最後の管理者の確認
			if(beforeAccount.getRole() == 99 && afterAccount.getRole() != 99) {
				boolean hasOtherAdmin = as.hasOtherAdmin(afterAccount.getAccountId());
				
				if(hasOtherAdmin == false) {
					request.setAttribute("errormessage", "最後の管理者を降格することはできません。");
					
					request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
						.forward(request, response);
					
					return;
				}
			}
			//メールアドレスの重複の確認
			boolean isMailDuplicateExcept = as.isMailDuplicateExcept(afterAccount.getMail(),afterAccount.getAccountId());
			
			if(isMailDuplicateExcept == true) {
				request.setAttribute("errormessage", "このメールアドレスは既に登録されています。");
				
				request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
					.forward(request, response);
				
				return;
			}
			//パスワードが入力されていた場合、されていない場合
			String password = afterAccount.getPassword();
			
			if(password == null || password.isBlank()) {
				as.updateWithoutPassword(afterAccount);
			}else {
				as.updateWithPassword(afterAccount);
			}
			
		}catch(SQLException e) {
			throw new ServletException(e);
		}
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