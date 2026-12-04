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
	
}