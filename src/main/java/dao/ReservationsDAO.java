package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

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
	public List<ReservationWithNames> S0020Search(int roomId, LocalDate startDay,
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

}

//メモ
// 入力されている検索条件だけ追加
//if (roomId != 0) {
//    sql.append("AND r.room_id = ? ");
//}
//
//if (startDay != null) {
//    sql.append("AND r.reservation_date >= ? ");
//}
//
//if (endDay != null) {
//    sql.append("AND r.reservation_date <= ? ");
//}
//
//if (accountId != 0) {
//    sql.append("AND r.account_id = ? ");
//}
//
//sql.append("ORDER BY r.reservation_date, r.start_time");
//
//List<ReservationWithNames> reservationList = new ArrayList<>();
//
//// PreparedStatementを使用
//try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
//
//    int index = 1;
//
//    // SQLの「?」に値を設定
//    if (roomId != 0) {
//        ps.setInt(index++, roomId);
//    }
//
//    if (startDay != null) {
//        ps.setObject(index++, startDay);
//    }
//
//    if (endDay != null) {
//        ps.setObject(index++, endDay);
//    }
//
//    if (accountId != 0) {
//        ps.setInt(index++, accountId);
//    }
//
//    try (ResultSet rs = ps.executeQuery()) {
//
//        while (rs.next()) {
//
//            reservationList.add(new ReservationWithNames(
//                    rs.getInt("reservation_id"),
//                    rs.getObject("reservation_date", LocalDate.class),
//                    rs.getObject("start_time", LocalTime.class),
//                    rs.getObject("end_time", LocalTime.class),
//                    rs.getInt("attendees"),
//                    rs.getString("purpose"),
//                    rs.getInt("account_id"),
//                    rs.getString("room_name"),
//                    rs.getString("account_name")
//            ));
//        }
//    }
//}
//
//return reservationList;
