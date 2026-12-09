package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import dao.AccountsDAO;
import model.Account;

public class AccountService {

	private final DataSource ds;

	public AccountService(DataSource ds) {
		this.ds = ds;
	}

	public Account login(String mail) throws SQLException {

		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);

			Account account = dao.findByMail(mail);

			return account;
		}

	}

	// ========================================
	// S0030：メールアドレス重複チェック
	// ========================================
	public boolean isMailDuplicate(String mail)
			throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			return dao.countByMail(mail) > 0;
		}
	}

	// ========================================
	// S0031：アカウント登録
	// ========================================
	public void register(Account account)
			throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			dao.insert(account);
		}
	}

	// ========================================
	// S0040・S0041：アカウント検索
	// ========================================
	public List<Account> searchAccounts(
			String name,
			String mail,
			int serachRole,
			//ここもidの追加が必要なため、修正した！
			int role,
			int accountId) throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			return dao.search(name, mail, serachRole, role, accountId);
		}
	}

	// ========================================
	// S0042：アカウント詳細取得
	// ========================================
	public Account findById(int accountId)
			throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			return dao.findById(accountId);

		}
	}

	// ========================================
	// S0042：入力チェック（更新ボタン押下時）
	// エラーなし → null／エラーあり → エラーメッセージ
	// ========================================
	public String validateEdit(Account after, String passwordConfirm, int operatorRole)
			throws SQLException {

		String name = after.getName();
		String mail = after.getMail();
		String password = after.getPassword();
		int role = after.getRole();

		// --- A. 入力チェック（DB不要） ---

		// 氏名：必須・文字数
		if (name == null || name.isBlank()) {
			return "氏名を入力してください。";
		}
		if (name.length() > 20) {
			return "氏名は20文字以内で入力してください。";
		}

		// メール：必須・文字数・形式
		if (mail == null || mail.isBlank()) {
			return "メールアドレスを入力してください。";
		}
		if (!mail.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
			return "メールアドレスを正しく入力してください。";
		}
		if (mail.length() > 100) {
			return "メールアドレスは100文字以内で入力してください。";
		}

		// ロール：1 / 2 / 99 のいずれか
		if (role == 0) {
			return "ロールを選択してください。";
		}
		if (role != 1 && role != 2 && role != 99) {
			return "ロールを正しく選択してください。";
		}

		// パスワード：入力がある場合のみ → 文字数・形式・確認用と一致
		boolean pwEntered = (password != null && !password.isEmpty())
				|| (passwordConfirm != null && !passwordConfirm.isEmpty());
		if (pwEntered) {
			if (password == null || password.isEmpty()) {
				return "パスワードを入力してください。";
			}
			if (password.length() < 8 || password.length() > 30) {
				return "パスワードは8〜30文字で入力してください。";
			}
			if (!password.equals(passwordConfirm)) {
				return "パスワードとパスワード（確認用）が一致しません。";
			}
		}

		// --- B. DBチェック（1つの接続で実行） ---
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);

			// 編集対象が存在するか
			// Account before = dao.findById(...);
			// null → エラー
			Account before = dao.findById(after.getAccountId());
			if (before == null) {
				return "指定されたアカウントが見つかりません。一覧から選び直してください。";
			}

			// 1-6：メール重複（自分以外）
			// dao.countByMailExcept(...) > 0 → エラー
			if (dao.countByMailExcept(mail, after.getAccountId()) > 0) {
				return "このメールアドレスは既に登録されています。";
			}

			// 1-11：総務(1)は一般/総務を管理者(99)に昇格できない
			// operatorRole == 1 && before のロール != 99 && after のロール == 99 → エラー
			if (operatorRole == 1 && before.getRole() != 99 && role == 99) {
				return "総務は管理者への昇格はできません。";
			}

			// 1-12：最後の管理者は降格できない
			if (before.getRole() == 99 && role != 99
					&& dao.countAdminExcept(after.getAccountId()) == 0) {
				return "最後の管理者を降格することはできません。";
			}

		}

		return null; // チェックOK
	}

	// ========================================
	// S0043：アカウント更新
	// パスワード変更なし
	// ========================================
	public void updateWithoutPassword(Account account)
			throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			dao.update(account);
		}
	}

	// ========================================
	// S0043：アカウント更新
	// パスワード変更あり
	// ========================================
	public void updateWithPassword(Account account)
			throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			dao.updateWithPassword(account);
		}
	}

	// ========================================
	// ログイン：アカウント取得
	// ========================================
	public Account findByMail(String mail)
			throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			//findByMailはmailの入力値と合致するデータベースの1行を取ってくる
			return dao.findByMail(mail);
		}
	}

	// ========================================
	// S0043：メール重複チェック（自分自身を除外）
	// ========================================
	public boolean isMailDuplicateExcept(String mail, int accountId)
			throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			return dao.countByMailExcept(mail, accountId) > 0;
		}
	}

	// ========================================
	// S0043・S0044：最後の管理者チェック
	// ========================================
	public boolean isNotAdmin(int accountId)
			throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			Account account = dao.findById(accountId);
			return account != null && account.getRole() != 99;
		}
	}

	// ========================================
	// S0043：当人以外に管理者がいるかどうかチェック
	// ========================================
	public boolean hasOtherAdmin(int accountId)
			throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			return dao.countAdminExcept(accountId) > 0;
		}
	}

	// ========================================
	// S0044：アカウント削除
	// ========================================
	public void delete(int accountId)
			throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			dao.delete(accountId);
		}
	}

}