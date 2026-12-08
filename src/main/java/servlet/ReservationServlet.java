package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import exception.ValidationException;
import model.Account;
import model.Reservation;
import model.ReservationWithNames;
import model.Room;
import service.ReservationService;

@WebServlet("/reservations")
public class ReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	//dataSorceの宣言をするよ！
	private DataSource dataSource;

	//init()メソッドを作成し、NmainjgException(e)の検知を可能にします！
	@Override
	public void init() throws ServletException {
		try {
			dataSource = (DataSource) new InitialContext().lookup("java:comp/env/jdbc/meetingRoomDb");
		} catch (NamingException e) {
			throw new ServletException("該当するデータベースが見つかりません！", e);
		}
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//actionの初期値を設定する
		String action = request.getParameter("action");

		if (action == null) {
			action = "";
		}

		//この部分のactionは、new(新規登録）S0010
		switch (action) {

		case "new" -> showNew(request, response);

		case "search" -> showSearch(request, response);

		case "list" -> showList(request, response);

		case "detail" -> showDetail(request, response);

		case "edit" -> showEdit(request, response);

		case "delConfirm" -> showDelConfirm(request, response);

		default -> showSearch(request, response);

		}
	}

	//S0010（予約登録）
	private void showNew(HttpServletRequest request,
			HttpServletResponse reponse) throws ServletException, IOException {
		//処理

	}

	// S0020 検索画面に遷移
	private void showSearch(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		//会議室及び予約者のプルダウンをサービスメソッドを導入する！
		try {
			ReservationService reservationService = new ReservationService(dataSource);

			List<Account> accountList = reservationService.findAllAccounts();
			List<Room> roomList = reservationService.findAllRooms();

			request.setAttribute("accountList", accountList);
			request.setAttribute("roomList", roomList);

			request.getRequestDispatcher("/WEB-INF/views/S0020search.jsp").forward(request, response);

		} catch (SQLException e) {
			throw new ServletException(e);
		}

	}

	//S0021 予約検索結果一覧
	private void showList(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		//検索があるかないかでそれぞれ別途に判断する
		String roomIdStr = request.getParameter("room_id");
		String startDateStr = request.getParameter("startDate");
		String endDateStr = request.getParameter("endDate");
		String accountIdStr = request.getParameter("account_id");

		//int型の場合の初期値は、0のため、0で初期化をする必要がある。 - ちなみにこの部分は追加部分のため、条件検索の際に必須ではない。
		int roomId = 0;
		LocalDate startDate = null;
		LocalDate endDate = null;
		int accountId = 0;

		//入力されていたら分岐をしていくという方法を取っていく！
		if (roomIdStr != null && !roomIdStr.isBlank()) {
			roomId = Integer.parseInt(roomIdStr);
		}

		if (startDateStr != null && !startDateStr.isBlank()) {
			startDate = LocalDate.parse(startDateStr);
		}

		if (endDateStr != null && !endDateStr.isBlank()) {
			endDate = LocalDate.parse(endDateStr);
		}

		if (accountIdStr != null && !accountIdStr.isBlank()) {
			accountId = Integer.parseInt(accountIdStr);
		}

		//ここからは、サービスクラスの呼び出し
		try {

			ReservationService reservationService = new ReservationService(dataSource);
			List<ReservationWithNames> ReservationWithNamesList = reservationService.findBySerach(roomId, startDate,
					endDate, accountId);

			//検索結果を使えるようにsetAttributeする！
			request.setAttribute("ReservationWithNames", ReservationWithNamesList);

			request.getRequestDispatcher("/WEB-INF/views/S0021list.jsp").forward(request, response);

		} catch (SQLException e) {
			throw new ServletException(e);
		}

	}

	//S0022 予約詳細
	private void showDetail(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		HttpSession session = request.getSession(false);

	    if (session == null ||
	        !(session.getAttribute("loginAccount") instanceof Account)) {

	        response.sendRedirect(request.getContextPath() + "/login");
	        return;
	    }

	    Account loginAccount =
	        (Account) session.getAttribute("loginAccount");

	    int loginId = loginAccount.getAccountId();
	    int role = loginAccount.getRole();

	    // 予約ID取得
	    int id;

	    try {
	        id = Integer.parseInt(request.getParameter("id"));

	        if (id <= 0) {
	            throw new NumberFormatException();
	        }

	    } catch (NumberFormatException e) {

	        session.setAttribute("detailError",
	            "指定された予約が見つかりません。一覧から選び直してください。");

	        response.sendRedirect(request.getContextPath()
	            + "/reservations?action=list");
	        return;
	    }

	    try {
	        ReservationService rs =
	            new ReservationService(dataSource);

	        // 予約詳細取得
	        ReservationWithNames reservation =
	        	    rs.getReservationDetail(id);

	        if (reservation == null) {

	            session.setAttribute("detailError",
	                "指定された予約が見つかりません。一覧から選び直してください。");

	            response.sendRedirect(request.getContextPath()
	                + "/reservations?action=list");
	            return;
	        }

	        // 編集・削除権限
	        boolean canEdit =
	            reservation.getAccountId() == loginId || role == 99;

	        request.setAttribute("reservation", reservation);
	        request.setAttribute("canEdit", canEdit);

	        request.getRequestDispatcher(
	            "/WEB-INF/views/S0022detail.jsp"
	        ).forward(request, response);

	    } catch (SQLException e) {
	        throw new ServletException(e);
	    }
	}

	//S0023
	private void showEdit(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);

	    if (session == null ||
	            !(session.getAttribute("loginAccount") instanceof Account)) {
	        response.sendRedirect(request.getContextPath() + "/login");
	        return;
	    }

	    Account loginAccount = (Account) session.getAttribute("loginAccount");
	    int loginId = loginAccount.getAccountId();
	    int role = loginAccount.getRole();

	    int id;

	    try {
	        id = Integer.parseInt(request.getParameter("id"));

	        if (id <= 0) {
	            throw new NumberFormatException();
	        }

	    } catch (NumberFormatException e) {
	        response.sendRedirect(request.getContextPath()
	                + "/reservations?action=list");
	        return;
	    }

	    try {
	        ReservationService rs = new ReservationService(dataSource);

	        Integer ownerId = rs.checkOwner(id);

	        // 予約者または管理者のみ編集可能
	        if (ownerId == null ||
	                (!ownerId.equals(loginId) && role != 99)) {
	            response.sendRedirect(request.getContextPath()
	                    + "/reservations?action=list");
	            return;
	        }

	        // 編集用予約データ取得
	        Reservation reservation = rs.getReservationForEdit(id);

	        if (reservation == null) {
	            response.sendRedirect(request.getContextPath()
	                    + "/reservations?action=list");
	            return;
	        }

	        // JSPへデータを渡す
	        request.setAttribute("reservation", reservation);
	        request.setAttribute("rooms", rs.findAllRooms());

	        // 古い編集データ削除
	        session.removeAttribute("editReservation");

	        // S0023へ遷移
	        request.getRequestDispatcher("/WEB-INF/views/S0023edit.jsp")
	                .forward(request, response);

	    } catch (SQLException e) {
	        throw new ServletException(e);
	    }
	}

	//S0025
	private void showDelConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
		HttpSession session = request.getSession(false);

	    

	    Account loginAccount =
	        (Account) session.getAttribute("loginAccount");

	    int loginId = loginAccount.getAccountId();
	    int role = loginAccount.getRole();

	    // 予約ID取得
	    int id;

	    try {
	        id = Integer.parseInt(request.getParameter("id"));

	        if (id <= 0) {
	            throw new NumberFormatException();
	        }

	    } catch (NumberFormatException e) {

	        response.sendRedirect(
	            request.getContextPath()
	            + "/reservations?action=list");
	        return;
	    }

	    try {
	        ReservationService rs =
	            new ReservationService(dataSource);

	        // 予約者取得
	        Integer ownerId = rs.checkOwner(id);

	        // 予約者または管理者のみ削除可能
	        if (ownerId == null ||
	            (!ownerId.equals(loginId) && role != 99)) {

	            response.sendError(
	                HttpServletResponse.SC_FORBIDDEN);
	            return;
	        }

	        // 予約詳細取得（名前付き）
	        Reservation reservation =
	            rs.getReservationForEdit(id);

	        if (reservation == null) {

	            response.sendError(
	                HttpServletResponse.SC_NOT_FOUND,
	                "予約が存在しません。");
	            return;
	        }

	        // JSPへ予約情報を渡す
	        request.setAttribute(
	            "reservation", reservation);
	        Room room = rs.findRoomById(reservation.getRoomId());

	        request.setAttribute("room", room);

	        // S0025 削除確認画面へ遷移
	        request.getRequestDispatcher(
	            "/WEB-INF/views/S0025deleteConfirm.jsp")
	            .forward(request, response);

	    } catch (SQLException e) {
	        throw new ServletException(e);
	}
	

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//Postもactionの初期化を行う必要がある！
		String action = request.getParameter("action");
		if (action == null) {
			action = "";
		}

		switch (action) {

		// S0011 新規登録確認
		case "newConfirm" -> showNewConfirm(request, response);

		// S0011 新規登録処理
		case "insert" -> insert(request, response);

		// S0011 新規登録画面へ戻る
		case "newBack" -> showNewBack(request, response);

		// S0024 編集確認
		case "editConfirm" -> showEditConfirm(request, response);

		// S0024 更新処理
		case "update" -> update(request, response);

		// S0024 編集画面へ戻る
		case "editBack" -> showEditBack(request, response);

		// S0025 削除処理
		case "delete" -> delete(request, response);

		// どのactionにも該当しない場合
		default -> {
			// 必要に応じてエラー処理や画面遷移
		}

		}

	}

	private void showNewConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//		処理
	}

	private void insert(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

	}

	private void showNewBack(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

	}

	private void showEditConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);

	    // ログイン確認
	    if (session == null ||
	        !(session.getAttribute("loginAccount") instanceof Account)) {

	        response.sendRedirect(request.getContextPath() + "/login");
	        return;
	    }

	    Account loginAccount =
	        (Account) session.getAttribute("loginAccount");

	    int loginId = loginAccount.getAccountId();
	    int role = loginAccount.getRole();

	    ReservationService rs = new ReservationService(dataSource);

	    // 予約ID取得
	    int id;

	    try {
	        id = Integer.parseInt(
	            request.getParameter("reservationId"));

	        if (id <= 0) {
	            throw new NumberFormatException();
	        }

	    } catch (NumberFormatException e) {
	        response.sendRedirect(request.getContextPath()
	            + "/reservations?action=list");
	        return;
	    }

	    try {

	        // 予約者確認
	        Integer ownerId = rs.checkOwner(id);

	        // 予約者または管理者のみ編集可能
	        if (ownerId == null ||
	            (!ownerId.equals(loginId) && role != 99)) {

	            response.sendError(
	                HttpServletResponse.SC_FORBIDDEN);
	            return;
	        }

	        // 入力チェック
	        ValidationException.validateEdit(request);

	        // 予約オブジェクト作成
	        Reservation reservation = new Reservation(
	            id,
	            Integer.parseInt(request.getParameter("roomId")),
	            ownerId,
	            LocalDate.parse(request.getParameter("reservationDate")),
	            LocalTime.parse(request.getParameter("startTime")),
	            LocalTime.parse(request.getParameter("endTime")),
	            Integer.parseInt(request.getParameter("attendees")),
	            request.getParameter("purpose"),
	            request.getParameter("note")
	        );

	        // エラー保存
	        Map<String, String> errors = new LinkedHashMap<>();

	        // 会議室取得
	        Room room = rs.findRoomById(reservation.getRoomId());

	        // 会議室存在チェック
	        if (room == null) {
	            errors.put("roomId",
	                "会議室が存在しません。");
	        }

	        // 定員チェック
	        if (room != null &&
	            reservation.getAttendees() > room.getCapacity()) {

	            errors.put("attendees",
	                "利用人数が会議室の定員を超えています。");
	        }

	        // 予約重複チェック
	        if (room != null) {

	            int overlap = rs.isOverlappingExcept(
	                id,
	                reservation.getRoomId(),
	                reservation.getReservationDate(),
	                reservation.getStartTime(),
	                reservation.getEndTime()
	            );

	            if (overlap > 0) {
	                errors.put("startTime",
	                    "指定された時間帯は既に予約されています。");
	            }
	        }

	        // エラーがあればまとめて返す
	        if (!errors.isEmpty()) {
	            throw new ValidationException(errors);
	        }

	        // 編集内容をセッションに保存
	        session.setAttribute("editReservation", reservation);

	        // S0024へデータを渡す
	        request.setAttribute("reservation", reservation);
	        request.setAttribute("room", room);

	        // S0024編集確認画面へ
	        request.getRequestDispatcher(
	            "/WEB-INF/views/S0024editConfirm.jsp"
	        ).forward(request, response);

	    } catch (ValidationException e) {

	        // エラーをJSPへ渡す
	        request.setAttribute("errors", e.getErrors());

	        try {
	            // 元の予約情報
	            request.setAttribute("reservation",
	                rs.getReservationForEdit(id));

	            // 会議室一覧
	            request.setAttribute("rooms",
	                rs.findAllRooms());

	        } catch (SQLException ex) {
	            throw new ServletException(ex);
	        }

	        // S0023編集画面へ戻る
	        request.getRequestDispatcher(
	            "/WEB-INF/views/S0023edit.jsp"
	        ).forward(request, response);

	        return;

	    } catch (NumberFormatException |
	             java.time.format.DateTimeParseException e) {

	        response.sendError(
	            HttpServletResponse.SC_BAD_REQUEST,
	            "入力形式が正しくありません。");

	    } catch (SQLException e) {
	        throw new ServletException(e);
	    }
		
	}

	private void update(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		
		{
			
			HttpSession session = request.getSession(false);

		    
		    Account loginAccount = (Account) session.getAttribute("loginAccount");
		    int loginId = loginAccount.getAccountId();
		    int role = loginAccount.getRole();

		    // セッションから編集内容取得
		    Reservation reservation =
		            (Reservation) session.getAttribute("editReservation");

		    if (reservation == null) {
		        response.sendRedirect(request.getContextPath()
		                + "/reservations?action=list");
		        return;
		    }

		    try {
		        ReservationService rs = new ReservationService(dataSource);

		        Integer ownerId = rs.checkOwner(reservation.getReservationId());

		        // 予約者または管理者のみ更新可能
		        if (ownerId == null ||
		                (!ownerId.equals(loginId) && role != 99)) {
		            response.sendError(HttpServletResponse.SC_FORBIDDEN);
		            return;
		        }

		        // 会議室存在・定員チェック
		        var room = rs.findRoomById(reservation.getRoomId());

		        if (room == null ||
		                reservation.getAttendees() > room.getCapacity()) {
		            throw new ValidationException("会議室または利用人数を確認してください。");
		        }

		        // 予約重複チェック
		        int overlap = rs.isOverlappingExcept(
		                reservation.getReservationId(),
		                reservation.getRoomId(),
		                reservation.getReservationDate(),
		                reservation.getStartTime(),
		                reservation.getEndTime()
		        );

		        if (overlap > 0) {
		            throw new ValidationException(
		                    "指定された時間帯は既に予約されています。");
		        }

		        // データベース更新
		        rs.updateReservation(reservation);

		        // セッションの編集データ削除
		        session.removeAttribute("editReservation");

		        // 予約一覧へ遷移
		        response.sendRedirect(request.getContextPath()
		                + "/dashboard");

		    } catch (ValidationException e) {

		    	// エラーを渡す
		        request.setAttribute("errors", e.getErrors());

		        // 予約情報
		        request.setAttribute("reservation", reservation);

		        try {
		            ReservationService rs2 =
		                new ReservationService(dataSource);

		            // 会議室情報
		            Room room = rs2.findRoomById(reservation.getRoomId());
		            request.setAttribute("room", room);

		            // 会議室一覧
		            request.setAttribute("rooms", rs2.findAllRooms());

		        } catch (SQLException ex) {
		            throw new ServletException(ex);
		        }

		        // S0023へ戻る
		        request.getRequestDispatcher(
		            "/WEB-INF/views/S0023edit.jsp"
		        ).forward(request, response);

		        return;

		    } catch (SQLException e) {
		        throw new ServletException(e);
		    }
			
			

		}
		

	}

	private void showEditBack(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);

	  

	    Account loginAccount = (Account) session.getAttribute("loginAccount");
	    int loginId = loginAccount.getAccountId();
	    int role = loginAccount.getRole();

	    // セッションから編集内容取得
	    Reservation reservation =
	            (Reservation) session.getAttribute("editReservation");

	    if (reservation == null) {
	        response.sendRedirect(request.getContextPath()
	                + "/reservations?action=list");
	        return;
	    }

	    try {
	        ReservationService rs = new ReservationService(dataSource);
	        Integer ownerId = rs.checkOwner(reservation.getReservationId());

	        // 予約者または管理者のみ編集可能
	        if (ownerId == null ||
	                (!ownerId.equals(loginId) && role != 99)) {
	            response.sendError(HttpServletResponse.SC_FORBIDDEN);
	            return;
	        }

	        // 編集内容をJSPへ渡す
	        request.setAttribute("reservation", reservation);
	        request.setAttribute("rooms", rs.findAllRooms());

	        // S0023へ戻る
	        request.getRequestDispatcher("/WEB-INF/views/S0023edit.jsp")
	                .forward(request, response);

	    } catch (SQLException e) {
	        throw new ServletException(e);
	    }
		

	}

	private void delete(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);

	    // ログイン確認
	    if (session == null ||
	            !(session.getAttribute("loginAccount") instanceof Account)) {
	        response.sendRedirect(request.getContextPath() + "/login");
	        return;
	    }

	    Account loginAccount = (Account) session.getAttribute("loginAccount");
	    int loginId = loginAccount.getAccountId();
	    int role = loginAccount.getRole();

	    // 予約ID取得
	    int id;

	    try {
	        id = Integer.parseInt(request.getParameter("reservationId"));

	        if (id <= 0) {
	            throw new NumberFormatException();
	        }

	    } catch (NumberFormatException e) {
	        response.sendRedirect(request.getContextPath()
	                + "/reservations?action=list");
	        return;
	    }

	    try {
	        ReservationService rs = new ReservationService(dataSource);

	        Integer ownerId = rs.checkOwner(id);

	        // 予約者または管理者のみ削除可能
	        if (ownerId == null ||
	                (!ownerId.equals(loginId) && role != 99)) {
	            response.sendError(HttpServletResponse.SC_FORBIDDEN);
	            return;
	        }

	        // 予約削除
	        rs.deleteReservation(id);

	        // 予約一覧へ遷移
	        response.sendRedirect(request.getContextPath()
	                + "/dashboardt");

	    } catch (SQLException e) {
	        throw new ServletException(e);
	    }
		
		
		
	}

}
