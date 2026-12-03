package dao;

import java.sql.SQLException;

import model.Account;

public class AccountsDAO {

	public Account findByMail(String mail) throws SQLException{
		String sql = """
				SELECT account_id, name, password,role
				FROM accounts
				WHERE mail = ?
				""";
	}

}
