//アカウント情報に関する複数のDB操作メソッド
//アカウント情報をデータベースに登録する処理実装のDAO
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Account;

public class AccountsDAO {

	private final Connection conn;

	// コンストラクタ
	public AccountsDAO(Connection conn) {
		this.conn = conn;
	}

	// S0030: メールアドレス重複チェック
	public int countByMail(String mail) throws SQLException {

		String sql = "SELECT COUNT(*) FROM accounts WHERE mail = ?";

		// try-with-resources処理:処理を終えたら自動的に接続プールをclose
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
}
