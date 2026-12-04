package service;
 
import java.sql.Connection;
import java.sql.SQLException;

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
 
}