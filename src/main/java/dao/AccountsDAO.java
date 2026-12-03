package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Account;


public class AccountsDAO {
	
	private final Connection conn;
	
	public AccountsDAO (Connection conn) {
		this.conn = conn;
	}

	public Account findById(int id) throws SQLException {

		String sql = """
				SELECT account_id, name, mail, role
				FROM accounts
				WHERE account_id = ?
				""";

		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {
					return new Account(
							rs.getInt("account_id"), rs.getString("name"),
							rs.getString("mail"), rs.getNString("password"), rs.getInt("role")

					);

				}

			}

		}

		return null;
	}

}
