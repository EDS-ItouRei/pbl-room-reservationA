package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import javax.sql.DataSource;

import dao.ReservationsDAO;
import model.ReservationWithNames;

public class ReservationService {

	private DataSource dataSource;

	public ReservationService(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	//予約結果を返すメソッド(S0020(予約検索条件入力))
	//ここ部分のコードを今から実装します！
	public List<ReservationWithNames> findBySerach(int roomId, LocalDate startDay, LocalDate endDay,
			int accountId) throws SQLException {

		try (Connection conn = dataSource.getConnection()) {

			//DAOの呼び出し
			ReservationsDAO dao = new ReservationsDAO(conn);

			//returnしてあげる！
			return dao.S0020Search(roomId, startDay, endDay, accountId);
		}
	}

}
