package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Account;

public class AccountsDAO {
	private final Connection conn;

	public AccountsDAO(Connection conn) {
		this.conn = conn;
	}

	// C0010 ログイン用（今村さん）
	public Account findByMail(String mail) throws SQLException {
		String sql = """
				SELECT account_id, name, password, role
				FROM accounts
				WHERE mail = ?
				""";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, mail);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return new Account(
							rs.getInt("account_id"), rs.getString("name"), mail,
							rs.getString("password"), rs.getInt("role"));
				}
			}
		}
		return null;
	}

	// S0020 予約者プルダウン
	public List<Account> findAll() throws SQLException {

		String sql = "select * from accounts order by account_id asc";

		List<Account> list = new ArrayList<>();

		try (PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				list.add(new Account(rs.getInt("account_id"), rs.getString("name"),
						rs.getString("mail"), rs.getString("password"), rs.getInt("role")));
			}
		}

		return list;

	}

	// S0040 アカウント検索
	public List<Account> search(String name, String mail, int role)
			throws SQLException {

		List<Account> serachList = new ArrayList<>();

		StringBuilder sql = new StringBuilder();

		sql.append("SELECT account_id, name, mail, role FROM accounts");
		sql.append(" WHERE 1 = 1");

		//検索条件が該当しない場合は！
		if (name != null) {
			sql.append(" AND name like ?");
		}

		if (mail != null) {
			sql.append(" AND mail = ?");
		}

		if (role != 0) {
			sql.append(" AND role = ?");
		}

		sql.append(" ORDER BY account_id");

		try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {

			ps.setString(1, name);
			ps.setString(2, mail);
			ps.setInt(3, role);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {

				}
			}

		}

		return new ArrayList<>();
	}

	// アカウント編集用（ニコラス）
	// 修正点: SELECT に password を追加（無いと getString("password") で SQLException）
	public Account findById(int id) throws SQLException {
		String sql = """
				SELECT account_id, name, mail, password, role
				FROM accounts
				WHERE account_id = ?
				""";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return new Account(
							rs.getInt("account_id"), rs.getString("name"),
							rs.getString("mail"), rs.getString("password"), rs.getInt("role"));
				}
			}
		}
		return null;
	}

	// S0030 メールアドレス重複チェック
	public int countByMail(String mail) throws SQLException {

		// TODO
		return 0;
	}

	// S0042 メールアドレス重複チェック（自分を除外）
	public int countByMailExcept(String mail, int id)
			throws SQLException {

		// TODO
		return 0;
	}

	// S0042 最後の管理者チェック
	public int countAdminExcept(int id) throws SQLException {

		// TODO
		return 0;
	}

	// S0031 アカウント登録
	public void insert(Account account) throws SQLException {

		// TODO
	}

	// S0043 アカウント更新（パスワード変更なし）
	public void update(Account account) throws SQLException {

		// TODO
	}

	// S0043 アカウント更新（パスワード変更あり）
	public void updateWithPassword(Account account)
			throws SQLException {

		// TODO
	}

	// S0044 アカウント削除
	public void delete(int id) throws SQLException {

		// TODO
	}
}
