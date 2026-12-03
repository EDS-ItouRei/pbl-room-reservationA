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
	public List<ReservationWithNames> S0020Search(String roomName, LocalDate startDay,
			LocalDate endDay, String reservationName) throws SQLException {

		String sql = "select re.reservation_date, re.start_time, re.end_time,"
				+ " ro.room_name, re.attendees, re.purpose,"
				+ " a.name from reservations as re join rooms as ro on re.room_id = ro.room_id"
				+ " join accounts as a on re.account_id = a.account_id"
				+ " where ro.room_name = ? and re.reservation_date between ? and ? and a.name = ?"
				+ " order by re.reservation_date asc, re.start_time asc";

		List<ReservationWithNames> reservationList = new ArrayList<>();

		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, roomName);
			ps.setObject(2, startDay);
			ps.setObject(3, endDay);
			ps.setString(4, reservationName);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {

					reservationList.add(new ReservationWithNames(
							rs.getObject("reservation_date", LocalDate.class),
							rs.getObject("start_time", LocalTime.class),
							rs.getObject("end_time", LocalTime.class),
							rs.getString("room_name"), rs.getInt("attendees"), rs.getString("purpose"),
							rs.getString("name")));
				}
			}
		}
		return reservationList;

	}

}
