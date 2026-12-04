package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import dao.AccountsDAO;
import exception.ValidationException;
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
    // S0030 → S0031：入力チェック（確認画面へ進む前）
    // ========================================

	public void validateRegistration(String name, String mail,
            String password, String confirmPassword, String roleStr)
            throws SQLException, ValidationException {

        try (Connection conn = ds.getConnection()) {
            AccountsDAO dao = new AccountsDAO(conn);

            Map<String, String> errors =
                    checkRegistration(dao, name, mail, password, confirmPassword, roleStr);

            if (!errors.isEmpty()) {
                throw new ValidationException(errors);
            }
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
			Integer role) throws SQLException {
		try (Connection conn = ds.getConnection()) {
			AccountsDAO dao = new AccountsDAO(conn);
			return dao.search(name, mail, role);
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