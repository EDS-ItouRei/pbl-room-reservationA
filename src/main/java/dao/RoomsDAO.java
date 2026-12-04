package dao;

import java.sql.Connection;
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

		// TODO
		return new ArrayList<>();
	}

	// S0010・S0023 会議室ID検索
	public Room findById(int id) throws SQLException {

		// TODO
		return null;
	}

}
