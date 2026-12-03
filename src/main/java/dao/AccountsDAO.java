package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Account;

public class AccountsDAO {

	private Connection conn;

	public AccountsDAO(Connection conn) {
		this.conn = conn;
	}

	public Account findByMail(String mail) throws SQLException {
		String sql = """
				SELECT account_id, name, password,role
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
}
