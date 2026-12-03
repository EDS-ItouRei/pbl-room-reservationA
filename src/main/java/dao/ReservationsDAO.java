package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import model.Reservation;

public class ReservationsDAO {

	private Connection conn;

	public ReservationsDAO(Connection conn) {
		this.conn = conn;
	}

	//S0010のSQL(会議室の予約）
	public void S0010Insert(int roomId, int accountId, LocalDate reservationDate,
			LocalTime startTime, LocalTime endTime, int attendees, String purpose,
			String note) throws SQLException {

		String sql = "Insert into room_id, account_id, reservation_date,"
				+ " start_time, end_time, attendees, purpose, note"
				+ " values (?, ?, ?, ?, ? ,?, ?)";

		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, roomId);
			ps.setInt(2, accountId);
			ps.setObject(3, reservationDate);
			ps.setObject(4, startTime);
			ps.setObject(5, endTime);
			ps.setInt(6, attendees);
			ps.setString(7, purpose);
			ps.setString(8, note);

			ps.executeUpdate();

		}

		//S0020SQL(予約検索条件入力)
		//会議室
		//利用日(from)
		//利用日(to)
		//予約者
		
		public List<Reservation> S0020Search(String roomName, LocalDate startDay,
				LocalDate endDay, String eservationName) throws SQLException{
			
			string sql = "select re.reservation_date, re.start_time, re.end_time,"
					+ " ro.room, re.attendees, re.purpose, "
					+ " a.name from reservations as re join rooms as ro on re.room_id = ro.room_id"
					+ " join accounts as a on re.account_id = a.account_id"
					+ " where ro.room_name = ? and between (re.reservation_date ? and ?) and a.name = ?"
					+ " order by re.reservation_date order by asc";
			
			List<Reservation> reservations = new ArrayList<>();
			
			try(PreparedStatement ps = conn.prepareStatement(sql)){
				ps.setString();
				
			}
			
		}

	}

}
