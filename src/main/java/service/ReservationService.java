package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import javax.sql.DataSource;

import dao.AccountsDAO;
import dao.ReservationsDAO;
import dao.RoomsDAO;
import model.Account;
import model.Reservation;
import model.ReservationWithNames;
import model.Room;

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
			return dao.search(roomId, startDay, endDay, accountId);
		}
	}

	//C0020 自分の今後の予約一覧
	public List<ReservationWithNames> getUpcomingReservations(int accountId) throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			ReservationsDAO dao = new ReservationsDAO(conn);

			return dao.findUpcomingByAccount(accountId);
		}
	}

	// S0022 予約詳細取得
	public ReservationWithNames getReservationDetail(int id) throws SQLException {

		try (Connection conn = dataSource.getConnection()) {
			ReservationsDAO dao = new ReservationsDAO(conn);

			return dao.findById(id);
		}

	}

	// S0022～S0025 予約者ID取得
	public Integer checkOwner(int id) throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			ReservationsDAO dao = new ReservationsDAO(conn);

			return dao.findOwnerId(id);
		}
	}

	// S0010 予約重複チェック
	public int isOverlapping(int roomId, LocalDate date, LocalTime start, LocalTime end) throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			ReservationsDAO dao = new ReservationsDAO(conn);

			//同じ会議室・同じ利用日で時間帯が重なる予約の件数を返す
			return dao.countOverlap(roomId, date, start, end);
		}
	}

	// S0023 予約重複チェック（自分の予約を除外）
	public int isOverlappingExcept(int id, int roomId, LocalDate date, LocalTime start, LocalTime end)
			throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			ReservationsDAO dao = new ReservationsDAO(conn);

			return dao.countOverlapExcept(id, roomId, date, start, end);
		}
	}

	// S0011 予約登録
	public void registerReservation(Reservation reservation) throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			ReservationsDAO dao = new ReservationsDAO(conn);
			dao.insert(reservation);
		}
	}

	// S0024 予約更新
	public void updateReservation(Reservation reservation) throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			ReservationsDAO dao = new ReservationsDAO(conn);
			dao.update(reservation);
		}
	}

	// S0025 予約削除
	public void deleteReservation(int id) throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			ReservationsDAO dao = new ReservationsDAO(conn);
			dao.delete(id);
		}
	}

	// S0044 アカウントに紐づく予約件数
	public int hasReservations(int accountId) throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			ReservationsDAO dao = new ReservationsDAO(conn);
			return dao.countByAccount(accountId);
		}
	}

	//S0010・S0020・S0023 会議室プルダウン
	public List<Room> findAllRooms() throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			return new RoomsDAO(conn).findAll();
		}
	}

	//S0020 予約者プルダウン
	public List<Account> findAllAccounts() throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			return new AccountsDAO(conn).findAll();
		}
	}

	//S0011・S0024 会議室の存在確認・定員チェック
	public Room findRoomById(int roomId) throws SQLException {
		try (Connection conn = dataSource.getConnection()) {
			return new RoomsDAO(conn).findById(roomId);
		}
	}
	
	// S0023 編集用予約取得
	public Reservation getReservationForEdit(int id) throws SQLException {

	    try (Connection conn = dataSource.getConnection()) {
	        ReservationsDAO dao = new ReservationsDAO(conn);
	        return dao.findReservationById(id);
	    }
	}

}
