package dao;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
}
 