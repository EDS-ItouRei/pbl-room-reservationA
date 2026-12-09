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
	public List<Account> search(String name, String mail, int searchRole)
			throws SQLException {
 
		List<Account> searchList = new ArrayList<>();
 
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
 
		// 1. 画面のプルダウンで権限が選ばれていたら絞り込む（未選択＝0ならスキップ）
		if (searchRole != 0) {
			sql.append(" AND role = ?");
		}
<<<<<<< HEAD

		//		if (role != 99) {
		//			sql.append(" AND account_id = ?");
		//		}

=======
 
		if (role != 99) {
			sql.append(" AND account_id = ?");
		}
 
>>>>>>> d6e2d238f9df51eceb19731689fba0edcf5891d9
		sql.append(" ORDER BY account_id asc");
 
		try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
 
			int index = 1;
 
			if (name != null) {
				ps.setString(index++, "%" + name + "%");
			}
 
			if (mail != null) {
				ps.setString(index++, mail);
			}
 
			if (searchRole != 0) {
				ps.setInt(index++, searchRole);
			}
<<<<<<< HEAD

//			if (role != 99) {
//				ps.setInt(index++, accountId);
//			}

=======
 
			if (role != 99) {
				ps.setInt(index++, accountId);
			}
 
>>>>>>> d6e2d238f9df51eceb19731689fba0edcf5891d9
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					searchList.add(new Account(rs.getInt("account_id"), rs.getString("name"),
							rs.getString("mail"), rs.getInt("role")));
				}
			}
		}
		return searchList;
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
 
		String sql = "SELECT COUNT(*) FROM accounts WHERE mail = ?";
 
		// try-with-resources処理:処理が終わったらPreparedStatementを自動でcloseする
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
 
			// SQLインジェクション対策
			ps.setString(1, mail);
 
			// SQLを実行・実行結果をResultSetに格納
			try (ResultSet rs = ps.executeQuery()) {
 
				//
				if (rs.next()) {
					return rs.getInt(1);
				}
			}
		}
 
		//なんらかの理由でrsに行が存在しない場合、0を返す
		return 0;
	}
 
	// S0042 メールアドレス重複チェック（自分を除外）
	public int countByMailExcept(String mail, int id)
			throws SQLException {
 
		String sql = """
				SELECT COUNT(*) AS mail_count FROM accounts
				WHERE mail = ? AND account_id != ?
				""";
 
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, mail);
			ps.setInt(2, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? rs.getInt("mail_count") : 0;
			}
		}
 
	}
 
	// S0042 最後の管理者チェック
	public int countAdminExcept(int id) throws SQLException {
 
		String sql = """
 
				SELECT COUNT(*) AS admin_count FROM accounts
				WHERE role = 99 AND account_id != ?
 
				""";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? rs.getInt("admin_count") : 0;
			}
		}
 
	}
 
	// S0031: アカウント登録処理
	public int insert(Account account) throws SQLException {
 
		String sql = "INSERT INTO accounts "
				+ "(name, mail, password, role) "
				+ "VALUES (?, ?, ?, ?)";
 
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
 
			ps.setString(1, account.getName());
			ps.setString(2, account.getMail());
			ps.setString(3, account.getPassword());
			ps.setInt(4, account.getRole());
 
			return ps.executeUpdate();
		}
	}
 
	// S0043 アカウント更新（パスワード変更なし）
	public void update(Account account) throws SQLException {
		String sql = """
				UPDATE accounts
				SET name = ?, mail = ?, role = ?
				WHERE account_id = ?
				""";
 
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
 
			ps.setString(1, account.getName());
			ps.setString(2, account.getMail());
			ps.setInt(3, account.getRole());
			ps.setInt(4, account.getAccountId());
 
			ps.executeUpdate();
		}
 
	}
 
	// S0043 アカウント更新（パスワード変更あり）
	public void updateWithPassword(Account account)
			throws SQLException {
		String sql = """
				UPDATE accounts
				SET name = ?, mail = ?, password = ?, role = ?
				WHERE account_id = ?
				""";
 
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
 
			ps.setString(1, account.getName());
			ps.setString(2, account.getMail());
			ps.setString(3, account.getPassword());
			ps.setInt(4, account.getRole());
			ps.setInt(5, account.getAccountId());
 
			ps.executeUpdate();
		}
 
	}
 
	// S0044 アカウント削除
	public void delete(int id) throws SQLException {
		 String sql = """
			        DELETE FROM accounts
			        WHERE account_id = ?
			        """;

		try (PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, id);

			int count = ps.executeUpdate();

			if (count == 0) {
				throw new SQLException(
						"削除対象のアカウントが見つかりません。");
			 }
		}
 
	}
}
 
 