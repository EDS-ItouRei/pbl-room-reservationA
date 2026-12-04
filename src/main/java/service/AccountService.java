//アカウント登録の業務処理を組み立てる
package service;

import java.sql.Connection;
import java.sql.SQLException;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import dao.AccountsDAO;
import model.Account;

public class AccountService {

	private final DataSource dataSource;

	// コンストラクタ
	public AccountService() throws NamingException {

		// DataSource取得
		InitialContext context = new InitialContext();

		dataSource = (DataSource) context.lookup(
				"java:comp/env/jdbc/meetingRoomDb");
	}

	// S0030：メールアドレス重複チェック
	// DAO呼び出し
	public boolean isMailDuplicate(String mail) throws SQLException {

		try (Connection conn = dataSource.getConnection()) {

			AccountsDAO dao = new AccountsDAO(conn);

			return dao.countByMail(mail) > 0;
		}
	}

	// S0031：アカウント登録処理
	// DAO呼び出し
	public int register(Account account) throws SQLException {

		try (Connection conn = dataSource.getConnection()) {

			AccountsDAO dao = new AccountsDAO(conn);

			return dao.insert(account);
		}
	}
}

public class AccountService {

	private DataSource dataSource;

	public boolean isMailDuplicate(String mail)
	
	int count = AccountsDAO.countByMail(mail);

	if (count > 0) {
	    // メールアドレスがすでに登録されている
	} else {
	    // メールアドレスは未登録
	}
}
}