package dao;

import java.sql.Connection;
<<<<<<< HEAD
=======
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Account;
>>>>>>> f5558ccc0817d28c22c5199a76e1bb70e224bb9c

public class AccountsDAO {

	private Connection conn;

	public AccountsDAO(Connection conn) {
		this.conn = conn;
	}

<<<<<<< HEAD
	//
	
=======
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
>>>>>>> f5558ccc0817d28c22c5199a76e1bb70e224bb9c
}
