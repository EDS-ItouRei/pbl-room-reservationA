package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Room;

public class RoomsDAO {

	private Connection conn;

	public RoomsDAO(Connection conn) {
		this.conn = conn;
	}

	// S0010・S0020・S0023 会議室一覧取得
	public List<Room> findAll() throws SQLException {

		 String sql = "SELECT room_id, room_name, capacity, floor, active_flg "
	               + "FROM rooms "
	               + "WHERE active_flg = 1 "
	               + "ORDER BY room_id ASC";
		List<Room> list = new ArrayList<>();

		try (PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				list.add(new Room(rs.getInt("room_id"), rs.getString("room_name"),
						rs.getInt("capacity"), rs.getString("floor"), rs.getInt("active_flg")));
			}
		}
		return list;
	}

	// S0010・S0023 会議室ID検索
	public Room findById(int id) throws SQLException {
		
		
		String sql = "SELECT * FROM rooms WHERE room_id = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, id);

	        try (ResultSet rs = ps.executeQuery()) {

	            if (rs.next()) {
	                return new Room(
	                    rs.getInt("room_id"),
	                    rs.getString("room_name"),
	                    rs.getInt("capacity"),
	                    rs.getString("floor"),
	                    rs.getInt("active_flg")
	                );
	            }
	        }
	    }

	    return null;

	}

}
