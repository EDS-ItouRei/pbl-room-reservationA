package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import exception.ValidationException;
import model.Account;
import service.AccountService;
import service.ReservationService;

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

		HttpSession session = request.getSession();

		session.removeAttribute("accountSearchName");
		session.removeAttribute("accountSearchMail");
		session.removeAttribute("accountSearchRole");

		try {
			//サービスを実装する
			ReservationService reservationService = new ReservationService(dataSource);

			//Account情報をプルダウンで使用できるようになるため、呼び出す！
			List<Account> accountList = reservationService.findAllAccounts();

			request.setAttribute("accountList", accountList);

			request.getRequestDispatcher("/WEB-INF/views/S0040search.jsp").forward(request, response);

		} catch (SQLException e) {
			throw new ServletException(e);
		}

	}

	//S0041 アカウント検索結果一覧
	private void showList(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		//一旦、セッションからint accountIdを取得するため、書いた！
		HttpSession session = request.getSession(false);
		Account loginUser = (session != null) ? (Account) session.getAttribute("loginAccount") : null;
		if (loginUser == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return;
		}

		// (追加)セッションからログイン者の権限とアカウントIDを取り出す！
		int role = loginUser.getRole();
		int accountId = loginUser.getAccountId();

		// ★追加①：上書きされる前の「前回の正しい検索条件」を退避しておく
		String prevName = (String) session.getAttribute("accountSearchName");
		String prevMail = (String) session.getAttribute("accountSearchMail");
		Integer prevRoleObj = (Integer) session.getAttribute("accountSearchRole");
		int prevRole = (prevRoleObj != null) ? prevRoleObj : 0;

		String name = request.getParameter("account_name");
		String mail = request.getParameter("account_mail");
		String roleStr = request.getParameter("role");

		// (追加)プルダウン用の検索条件として初期化
		int searchRole = 0;

		try {
			// 新しい検索条件が送られた場合は保存する
			if (name != null || mail != null || roleStr != null) {
				if (name != null && name.isBlank()) {
					name = null;
				}
				if (mail != null && mail.isBlank()) {
					mail = null;
				}
				if (roleStr != null && !roleStr.isBlank()) {
					searchRole = Integer.parseInt(roleStr);

					// ★追加②：1（総務）, 2（一般）, 99（管理者）以外はエラーにする！
					if (searchRole != 1 && searchRole != 2 && searchRole != 99 && searchRole != 0) {
						throw new NumberFormatException("不正な権限ID");
					}

				}

				session.setAttribute("accountSearchName", name);
				session.setAttribute("accountSearchMail", mail);
				session.setAttribute("accountSearchRole", searchRole);

			} else {
				name = (String) session.getAttribute("accountSearchName");
				mail = (String) session.getAttribute("accountSearchMail");
				Integer savedRole = (Integer) session.getAttribute("accountSearchRole");
				searchRole = (savedRole != null) ? savedRole : 0;
			}
		} catch (NumberFormatException e) {
			// ★追加③：role=abcde や role=5 等が来たら、退避していた前回の条件に戻して一覧を保持する
			name = prevName;
			mail = prevMail;
			searchRole = prevRole;

			session.setAttribute("accountSearchName", prevName);
			session.setAttribute("accountSearchMail", prevMail);
			session.setAttribute("accountSearchRole", prevRole);

			// ▼ この1行を追加しないと、画面にエラーメッセージが出ません！
			request.setAttribute("errormessage", "不正な検索条件が指定されました。検索画面からやり直してください。");
		}

		//ここからは、サービスクラスの呼び出しを行う！
		try {

			AccountService accountService = new AccountService(dataSource);

			List<Account> accountList = accountService.searchAccounts(name, mail, searchRole);

			//データが存在するかのチェックをしていた！
			//System.out.println("検索件数：" + accountList.size());
			if (accountList == null || accountList.isEmpty()) {
				request.setAttribute("errorMessage", "該当するアカウントがありません。");
			} else {
				request.setAttribute("accountList", accountList);
			}
			request.getRequestDispatcher("/WEB-INF/views/S0041list.jsp")
					.forward(request, response);

		} catch (SQLException e) {
			throw new ServletException(e);
		}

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

		// ③ 編集対象IDと変更前ロールをセッションに保存
		HttpSession session = request.getSession();
		session.setAttribute("accountId", accountId);
		session.setAttribute("beforeRole", account.getRole()); // JSPのプルダウン制御用
		session.removeAttribute("editAccount"); // 前回の確認用データを消す
		request.setAttribute("account", account); // 初期表示用

		// ④ S0042を表示
		request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
				.forward(request, response);
	}

	//S0044 アカウント詳細削除確認
	private void showDelConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		AccountService service = new AccountService(dataSource);

		//accountIdの形式確認（数値であり、指定されているか）
		int accountId;

		try {
			accountId = Integer.parseInt(request.getParameter("id"));
		} catch (NumberFormatException e) {

			request.setAttribute("errormessage",
					"指定されたアカウントが見つかりません。一覧から選び直してください。");

			HttpSession session = request.getSession(false);

			Account loginAccount = (Account) session.getAttribute("loginAccount");

			try {
				List<Account> accountList = service.searchAccounts(
						null,
						null,
						0);

				request.setAttribute("accountList", accountList);
			} catch (SQLException ex) {
				throw new ServletException(ex);
			}

			request.getRequestDispatcher("/WEB-INF/views/S0041list.jsp")
					.forward(request, response);

			return;
		}
		//アカウントの確認
		Account account;

		try {
			account = service.findById(accountId);

			if (account == null) {
				request.setAttribute("errormessage", "指定されたアカウントが見つかりません。一覧から選び直してください。");

				HttpSession session = request.getSession(false);

				Account loginAccount = (Account) session.getAttribute("loginAccount");

				List<Account> accountList = service.searchAccounts(
						null,
						null,
						0);

				request.setAttribute("accountList", accountList);

				request.getRequestDispatcher("/WEB-INF/views/S0041list.jsp")
						.forward(request, response);

				return;
			}
		} catch (SQLException e) {
			throw new ServletException(e);
		}

		HttpSession session = request.getSession(false);

		Account loginAccount = (Account) session.getAttribute("loginAccount");

		// 削除対象に該当するエラーをまとめる
		StringBuilder errors = new StringBuilder();

		// 自分自身の削除禁止
		if (loginAccount.getAccountId() == account.getAccountId()) {
			errors.append("自分自身のアカウントは削除できません。\n");
		}

		// 管理者の削除禁止
		if (account.getRole() == 99) {
			errors.append("管理者アカウントは削除できません。先にロールを変更してください。\n");
		}

		// 予約ありの削除禁止
		ReservationService reservationService = new ReservationService(dataSource);

		int reservationCount;
		try {
			reservationCount = reservationService.hasReservations(accountId);
		} catch (SQLException e) {
			throw new ServletException(e);
		}

		if (reservationCount >= 1) {
			errors.append("このアカウントには予約が存在するため削除できません。\n");
		}

		// エラーがあればまとめて設定
		if (errors.length() > 0) {
			request.setAttribute("errormessage", errors.toString());
		}

		// 削除対象のアカウント情報をJSPへ渡す
		request.setAttribute("account", account);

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

	//追加:S0031 アカウント登録確認（S0030の入力チェック）
	private void showNewConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		// ① フォームの入力値を受け取る
		String name = request.getParameter("name");
		String mail = request.getParameter("mail");
		String password = request.getParameter("password");
		String passwordConfirm = request.getParameter("passwordConfirm");
		String roleStr = request.getParameter("role");

		if (name == null && mail == null && password == null && passwordConfirm == null && roleStr == null) {
			Map<String, String> errors = new HashMap<>();
			errors.put("common", "操作をやり直してください。入力内容が保持されていません。");
			// JSPに全体エラー用の枠（${errorMessage}など）があるなら、Mapは不要！
			request.setAttribute("errorMessage", errors);
			request.getRequestDispatcher("/WEB-INF/views/S0030form.jsp")
					.forward(request, response);
			return;
		}

		// ② staticメソッドなので new せずにクラス名から呼ぶ。戻り値はMap
		Map<String, String> errors = ValidationException.getValidate(name, mail, password, passwordConfirm, roleStr);

		// ③メールアドレス重複チェック
		try {
			AccountService service = new AccountService(dataSource);
			if (!errors.containsKey("mail") && service.isMailDuplicate(mail)) {
				errors.put("mail", "このメールアドレスは既に登録されています。");
			}
		} catch (SQLException e) {
			throw new ServletException(e);
		}

		// ④ エラーが1つでもあればS0030へ戻す
		if (!errors.isEmpty()) {
			request.setAttribute("errors", errors);
			request.setAttribute("name", name);
			request.setAttribute("mail", mail);
			request.setAttribute("role", roleStr);
			request.getRequestDispatcher("/WEB-INF/views/S0030form.jsp")
					.forward(request, response);
			return;
		}

		//roleの部分をInteger.ParseIntにしないといけない！
		int role = Integer.parseInt(roleStr);

		//sessionをしてあげないといけない！
		HttpSession session = request.getSession();
		//登録用のデータは、ログイン情報（role・nameなど）を上書きしないように、
		//セッションにnew〜という名前で保存
		session.setAttribute("newName", name);
		session.setAttribute("newMail", mail);
		session.setAttribute("newPassword", password);
		session.setAttribute("newRole", role);
		// エラーなし → S0031へ
		request.getRequestDispatcher("/WEB-INF/views/S0031formConfirm.jsp")
				.forward(request, response);
	}

	//S0031 OK
	private void insert(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		// ① セッションを取得
		HttpSession session = request.getSession();

		// ② S0030で保存した値を取り出す（保存したときの型にキャスト）
		String name = (String) session.getAttribute("newName");
		String mail = (String) session.getAttribute("newMail");
		String password = (String) session.getAttribute("newPassword");
		Integer role = (Integer) session.getAttribute("newRole");

		// ③ NULLチェック(問題があれば登録画面へ 例:URLに直接POSTされた等)
		if (name == null || mail == null || password == null || role == null) {
			 // 画面全体のエラーメッセージを作成
		    Map<String, String> errorMessage = new LinkedHashMap<>();

		    errorMessage.put(
		            "common",
		            "操作をやり直してください。入力内容が保持されていません。");
		    // JSPへエラーメッセージを渡す
		    request.setAttribute("errorMessage", errorMessage);
		    // 登録用の一時データを削除
		    removeNewAccount(session);
		    // S0030へforward
		    request.getRequestDispatcher(
		            "/WEB-INF/views/S0030form.jsp")
		            .forward(request, response);

		    return;
		}

		try {
			AccountService service = new AccountService(dataSource);

			// ④ 登録直前の重複チェック
			if (service.isMailDuplicate(mail)) {
				removeNewAccount(session);

				Map<String, String> errors = new LinkedHashMap<>();
				errors.put("mail", "このメールアドレスは既に登録されています。");

				request.setAttribute("errors", errors);
				request.setAttribute("name", name);
				request.setAttribute("mail", mail);
				request.setAttribute("role", String.valueOf(role));
				request.getRequestDispatcher("/WEB-INF/views/S0030form.jsp")
						.forward(request, response);
				return;
			}

			// ⑤ Accountにまとめて登録（account_idはAUTO_INCREMENTなので0）
			Account account = new Account(0, name, mail, password, role);
			service.register(account);

		} catch (SQLException e) {
			throw new ServletException(e);
		}

		// ⑥ 使い終わったデータをセッションから削除してダッシュボードへ
		removeNewAccount(session);
		response.sendRedirect(request.getContextPath() + "/dashboard");
	}

	// 登録用データをセッションから削除する（insert・キャンセルで共通）
	private void removeNewAccount(HttpSession session) {
		session.removeAttribute("newName");
		session.removeAttribute("newMail");
		session.removeAttribute("newPassword");
		session.removeAttribute("newRole");
	}

	//S0031 キャンセル
	private void showNewBack(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		// ① セッションを取得
		HttpSession session = request.getSession();

		// ② S0030で保存した値を取り出す（パスワードは取り出さない）
		String name = (String) session.getAttribute("newName");
		String mail = (String) session.getAttribute("newMail");
		Integer role = (Integer) session.getAttribute("newRole");

		// ③ パスワード以外をS0030に戻す
		request.setAttribute("name", name);
		request.setAttribute("mail", mail);
		if (role != null) {
			request.setAttribute("role", String.valueOf(role));
		}

		// ④ 登録用データをセッションから削除
		removeNewAccount(session);

		// ⑤ S0030を表示
		request.getRequestDispatcher("/WEB-INF/views/S0030form.jsp")
				.forward(request, response);
	}

	//S0042 更新ボタン押下 → チェックOKならS0043へ
	private void showEditConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession();

		// ① 編集対象IDはセッションから取得（画面の値は信用しない）
		Integer accountId = (Integer) session.getAttribute("accountId");
		if (accountId == null) {
			backToList(request, response);
			return;
		}

		// ② 入力値の取得
		String name = request.getParameter("name");
		String mail = request.getParameter("mail");
		String password = request.getParameter("password");
		String passwordConfirm = request.getParameter("passwordConfirm");
		String roleStr = request.getParameter("role");

		// ロール：未選択 → 0、数値以外 → -1（メッセージはServiceで判定）
		int role;
		if (roleStr == null || roleStr.isEmpty()) {
			role = 0;
		} else {
			try {
				role = Integer.parseInt(roleStr);
			} catch (NumberFormatException e) {
				role = -1;
			}
		}

		// パスワード未入力 → null（S0043で「変更なし」と判定される）
		if (password != null && password.isEmpty()) {
			password = null;
		}

		Account after = new Account(accountId, name, mail, password, role);
		Account loginAccount = (Account) session.getAttribute("loginAccount");

		// ③ 入力チェック
		String error;
		try {
			AccountService service = new AccountService(dataSource);
			error = service.validateEdit(after, passwordConfirm, loginAccount.getRole());
		} catch (SQLException e) {
			throw new ServletException(e);
		}

		// ④ エラーあり → 入力値を保持してS0042へ戻す
		if (error != null) {
			request.setAttribute("errormessage", error);
			request.setAttribute("account", after);
			request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
					.forward(request, response);
			return;
		}

		// ⑤ エラーなし → 変更後データをセッションに保存してS0043へ
		session.setAttribute("editAccount", after);
		request.getRequestDispatcher("/WEB-INF/views/S0043editConfirm.jsp")
				.forward(request, response);
	}

	//S0043 OK
	private void update(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		//確認用セッション取り出し
		Account afterAccount = (Account) session.getAttribute("editAccount");

		//確認用アカウントの存在を確認
		if (afterAccount == null) {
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
			if (beforeAccount == null) {
				request.setAttribute("errormessage", "指定されたアカウントが見つかりません。");

				request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
						.forward(request, response);

				return;
			}

			int afterRole = afterAccount.getRole();

			//ロールの確認
			if (afterRole != 1 && afterRole != 2 && afterRole != 99) {
				request.setAttribute("errormessage", "ロールを正しく選択してください。");

				request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
						.forward(request, response);

				return;
			}

			// 総務による管理者への変更を制限
			Account loginAccount = (Account) session.getAttribute("loginAccount");
			Integer beforeRole = (Integer) session.getAttribute("beforeRole");

			if (loginAccount.getRole() == 1
					&& beforeRole != null
					&& beforeRole != 99
					&& (beforeAccount.getRole() == 99
							|| afterAccount.getRole() == 99)) {

				request.setAttribute("errormessage",
						"総務は管理者への昇格はできません。");

				request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
						.forward(request, response);
				return;
			}

			//最後の管理者の確認
			if (beforeAccount.getRole() == 99 && afterAccount.getRole() != 99) {
				boolean hasOtherAdmin = as.hasOtherAdmin(afterAccount.getAccountId());

				if (hasOtherAdmin == false) {
					request.setAttribute("errormessage", "最後の管理者を降格することはできません。");

					request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
							.forward(request, response);

					return;
				}
			}
			//メールアドレスの重複の確認
			boolean isMailDuplicateExcept = as.isMailDuplicateExcept(afterAccount.getMail(),
					afterAccount.getAccountId());

			if (isMailDuplicateExcept == true) {
				request.setAttribute("errormessage", "このメールアドレスは既に登録されています。");

				request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
						.forward(request, response);

				return;
			}

			//DB更新の実行
			//条件：パスワードが入力されていた場合、されていない場合
			String password = afterAccount.getPassword();

			if (password == null || password.isBlank()) {
				as.updateWithoutPassword(afterAccount);
			} else {
				as.updateWithPassword(afterAccount);
			}

			//確認用セッションを削除
			session.removeAttribute("editAccount");

		} catch (SQLException e) {
			throw new ServletException(e);
		}
		//処理
		response.sendRedirect(request.getContextPath() + "/dashboard");
	}

	//S0043 キャンセル
	private void showEditBack(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		//確認用セッション取り出し
		Account afterAccount = (Account) session.getAttribute("editAccount");

		//確認用アカウントの存在を確認
		if (afterAccount == null) {
			request.setAttribute("errormessage", "操作をやり直してください。");
			request.getRequestDispatcher("/WEB-INF/views/S0041list.jsp")
					.forward(request, response);

			return;
		}

		//パスワードを空欄にしたアカウントを作成
		Account backAccount = new Account(
				afterAccount.getAccountId(),
				afterAccount.getName(),
				afterAccount.getMail(),
				"",
				afterAccount.getRole());

		request.setAttribute("backAccount", backAccount);

		session.removeAttribute("editAccount");
		request.getRequestDispatcher("/WEB-INF/views/S0042edit.jsp")
				.forward(request, response);
	}

	//S0044 OK
	private void delete(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		AccountService service = new AccountService(dataSource);

		//accountIdの形式確認（数値であり、指定されているか）
		int accountId;

		try {
			accountId = Integer.parseInt(request.getParameter("id"));
		} catch (NumberFormatException e) {

			request.setAttribute("errormessage",
					"指定されたアカウントが見つかりません。一覧から選び直してください。");

			HttpSession session = request.getSession(false);
			Account loginAccount = (Account) session.getAttribute("loginAccount");

			try {
				List<Account> accountList = service.searchAccounts(
						null,
						null,
						0);

				request.setAttribute("accountList", accountList);

			} catch (SQLException ex) {
				throw new ServletException(ex);
			}

			request.getRequestDispatcher("/WEB-INF/views/S0041list.jsp")
					.forward(request, response);

			return;
		}
		//アカウントの確認
		Account account;

		try {
			account = service.findById(accountId);

			if (account == null) {
				request.setAttribute("errormessage", "指定されたアカウントが見つかりません。一覧から選び直してください。");

				HttpSession session = request.getSession(false);
				Account loginAccount = (Account) session.getAttribute("loginAccount");

				List<Account> accountList = service.searchAccounts(
						null,
						null,
						0);

				request.setAttribute("accountList", accountList);

				request.getRequestDispatcher("/WEB-INF/views/S0041list.jsp")
						.forward(request, response);

				return;
			}
		} catch (SQLException e) {
			throw new ServletException(e);
		}

		HttpSession session = request.getSession(false);

		Account loginAccount = (Account) session.getAttribute("loginAccount");

		// 削除対象に該当するエラーをまとめる
		StringBuilder errors = new StringBuilder();

		// 自分自身の削除禁止
		if (loginAccount.getAccountId() == account.getAccountId()) {
			errors.append("自分自身のアカウントは削除できません。\n");
		}

		// 管理者の削除禁止
		if (account.getRole() == 99) {
			errors.append("管理者アカウントは削除できません。先にロールを変更してください。\n");
		}

		// 予約ありの削除禁止
		ReservationService reservationService = new ReservationService(dataSource);

		int reservationCount;
		try {
			reservationCount = reservationService.hasReservations(accountId);
		} catch (SQLException e) {
			throw new ServletException(e);
		}

		if (reservationCount >= 1) {
			errors.append("このアカウントには予約が存在するため削除できません。\n");
		}

		// エラーがあればまとめて設定
		if (errors.length() > 0) {
			request.setAttribute("errormessage", errors.toString());
		}

		// エラーがある場合は削除しない
		if (request.getAttribute("errormessage") != null) {

			request.setAttribute("account", account);

			request.getRequestDispatcher("/WEB-INF/views/S0044deleteConfirm.jsp")
					.forward(request, response);

			return;
		}

		try {
			service.delete(accountId);
		} catch (SQLException e) {
			throw new ServletException(e);
		}

		response.sendRedirect(request.getContextPath() + "/dashboard");
	}

	//S0042〜S0044共通：対象アカウントが見つからない → S0041へ戻す
	private void backToList(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession();

		String name = (String) session.getAttribute("accountSearchName");
		String mail = (String) session.getAttribute("accountSearchMail");
		Integer roleObj = (Integer) session.getAttribute("accountSearchRole");
		int role = (roleObj != null) ? roleObj : 0;

		try {
			AccountService service = new AccountService(dataSource);
			List<Account> accountList = service.searchAccounts(name, mail, role);
			request.setAttribute("accountList", accountList);

		} catch (SQLException e) {
			throw new ServletException(e);
		}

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