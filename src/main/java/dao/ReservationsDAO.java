package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import model.Reservation;
import model.ReservationWithNames;

public class ReservationsDAO {

	private Connection conn;

	public ReservationsDAO(Connection conn) {
		this.conn = conn;
	}

	//S0020SQL(予約検索条件入力)
	//会議室
	//利用日(from)
	//利用日(to)
	//予約者

	//引数の条件は、入力した内容のみという事なので、分岐の＋－がある！
	public List<ReservationWithNames> search(int roomId, LocalDate startDay,
			LocalDate endDay, int accountId) throws SQLException {

		StringBuilder sql = new StringBuilder();

		sql.append("SELECT"
				+ " r.reservation_id, r.reservation_date, r.start_time, r.end_time,"
				+ " r.attendees, r.purpose, r.account_id, rm.room_name, a.name"
				+ " AS"
				+ " account_name"
				+ " FROM"
				+ " reservations r"
				+ " JOIN"
				+ " rooms rm"
				+ " ON"
				+ " r.room_id = rm.room_id"
				+ " JOIN"
				+ " accounts a "
				+ " ON"
				+ " r.account_id = a.account_id"
				+ " WHERE"
				+ " 1 = 1");

		//入力されている内容だけ条件を追加させていく！
		if (roomId != 0) {
			sql.append(" and r.room_id = ?");
		}

		//開始日の設定(r.reservation_date以降)という事！
		if (startDay != null) {
			sql.append(" and r.reservation_date >= ?");
		}

		//終了日の設定(r.reservation_date以前)という事！
		if (endDay != null) {
			sql.append(" and r.reservation_date <= ?");
		}

		if (accountId != 0) {
			sql.append(" and r.account_id = ?");
		}

		sql.append(" order by r.reservation_date, r.start_time");

		List<ReservationWithNames> reservationList = new ArrayList<>();

		try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {

			//条件を追加した行くために、int indexを作成する！
			int index = 1;

			if (roomId != 0) {
				ps.setInt(index++, roomId);
			}

			if (startDay != null) {
				ps.setObject(index++, startDay);
			}

			if (endDay != null) {
				ps.setObject(index++, endDay);
			}

			if (accountId != 0) {
				ps.setInt(index++, accountId);
			}

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					reservationList.add(new ReservationWithNames(
							rs.getInt("reservation_id"),
							rs.getObject("reservation_date", LocalDate.class),
							rs.getObject("start_time", LocalTime.class),
							rs.getObject("end_time", LocalTime.class),
							rs.getInt("attendees"),
							rs.getString("purpose"),
							rs.getInt("account_id"),
							rs.getString("room_name"),
							rs.getString("account_name")));
				}
			}
		}
		return reservationList;
	}

	// C0020 自分の今後の予約一覧
	public List<ReservationWithNames> findUpcomingByAccount(int accountId)
			throws SQLException {

		List<ReservationWithNames> reservationList = new ArrayList<>();

		//今後の予定のSQLの部分で、「ANDで現在の日より後」かつ「該当日と同じなら、終了時刻が現在時刻よりも前」！
		String sql = "SELECT r.reservation_date, r.start_time, r.end_time,"
				+ " r.purpose, rm.room_name"
				+ " FROM reservations r"
				+ " JOIN rooms rm ON r.room_id = rm.room_id"
				+ " JOIN accounts a ON r.account_id = a.account_id"
				+ " WHERE r.account_id = ?"
				+ " AND ("
				+ "   r.reservation_date > CURRENT_DATE"
				+ "   OR (r.reservation_date = CURRENT_DATE AND r.end_time > CURRENT_TIME)"
				+ " )"
				+ " ORDER BY r.reservation_date, r.start_time";

		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, accountId);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					reservationList.add(new ReservationWithNames(
							rs.getObject("reservation_date", LocalDate.class),
							rs.getObject("start_time", LocalTime.class),
							rs.getObject("end_time", LocalTime.class),
							rs.getString("purpose"), rs.getString("room_name")));
				}
			}

			return reservationList;
		}

	}

	// S0022 予約詳細取得
	public ReservationWithNames findById(int id)
			throws SQLException {

		// TODO
		return null;
	}

	// S0022～S0025 予約者ID取得
	public Integer findOwnerId(int id)
			throws SQLException {

		// TODO
		return null;
	}

	// S0010 予約重複チェック
	public int countOverlap(
			int roomId,
			LocalDate date,
			LocalTime start,
			LocalTime end) throws SQLException {

		// TODO
		return 0;
	}

	// S0023 予約重複チェック（自分の予約を除外）
	public int countOverlapExcept(
			int id,
			int roomId,
			LocalDate date,
			LocalTime start,
			LocalTime end) throws SQLException {

		// TODO
		return 0;
	}

	// S0011 予約登録
	public void insert(Reservation reservation)
			throws SQLException {

		// TODO
	}

	// S0024 予約更新
	public void update(Reservation reservation)
			throws SQLException {

		// TODO
	}

	// S0025 予約削除
	public void delete(int id) throws SQLException {

		// TODO
	}

	// S0044 アカウントに紐づく予約件数
	public int countByAccount(int accountId)
			throws SQLException {

		// TODO
		return 0;
	}

}
