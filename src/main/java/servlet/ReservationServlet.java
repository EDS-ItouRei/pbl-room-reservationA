package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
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

    private DataSource dataSource;

    @Override
    public void init() throws ServletException {
        try {
            dataSource = (DataSource) new InitialContext()
                    .lookup("java:comp/env/jdbc/meetingRoomDb");
        } catch (NamingException e) {
            throw new ServletException(
                    "該当するデータベースが見つかりません！", e);
        }
    }

    // ==============================
    // GET
    // ==============================

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "";
        }

        switch (action) {
            case "new" -> showNew(request, response);
            case "search" -> showSearch(request, response);
            case "list" -> showList(request, response);
            case "detail" -> showDetail(request, response);
            case "edit" -> showEdit(request, response);
            case "delConfirm" -> showDelConfirm(request, response);

            // キャンセル処理
            case "cancel" -> cancelReservation(request, response);

            default -> showSearch(request, response);
        }
    }

    // ==============================
    // S0010 予約登録
    // ==============================

    private void showNew(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {
            ReservationService rs =
                    new ReservationService(dataSource);

            request.setAttribute("rooms", rs.findAllRooms());

            request.setAttribute(
                    "reservationDate",
                    LocalDate.now().toString());

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0010form.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // ==============================
    // S0020 予約検索
    // ==============================

    private void showSearch(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        session.removeAttribute("search_roomId");
        session.removeAttribute("search_startDate");
        session.removeAttribute("search_endDate");
        session.removeAttribute("search_accountId");

        try {
            ReservationService reservationService =
                    new ReservationService(dataSource);

            List<Account> accountList =
                    reservationService.findAllAccounts();

            List<Room> roomList =
                    reservationService.findAllRooms();

            request.setAttribute("accountList", accountList);
            request.setAttribute("roomList", roomList);

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0020search.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // ==============================
    // S0021 予約検索結果一覧
    // ==============================

    private void showList(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // 検索結果一覧を元の画面として保存
        session.setAttribute("returnPage", "list");

        String roomIdStr =
                request.getParameter("room_id");

        String startDateStr =
                request.getParameter("startDate");

        String endDateStr =
                request.getParameter("endDate");

        String accountIdStr =
                request.getParameter("account_id");

        // 新しい検索条件がある場合は保存
        if (roomIdStr != null ||
                startDateStr != null ||
                endDateStr != null ||
                accountIdStr != null) {

            session.setAttribute(
                    "search_roomId", roomIdStr);

            session.setAttribute(
                    "search_startDate", startDateStr);

            session.setAttribute(
                    "search_endDate", endDateStr);

            session.setAttribute(
                    "search_accountId", accountIdStr);

        } else {

            // キャンセルで戻った場合は検索条件を復元
            roomIdStr =
                    (String) session.getAttribute("search_roomId");

            startDateStr =
                    (String) session.getAttribute("search_startDate");

            endDateStr =
                    (String) session.getAttribute("search_endDate");

            accountIdStr =
                    (String) session.getAttribute("search_accountId");
        }

<<<<<<< HEAD
			    response.sendRedirect(request.getContextPath()
			            + "/reservations?action=list");
			    return;
			}

			// 削除権限がない場合
			if (!ownerId.equals(loginId) && role != 99) {
			    session.setAttribute("detailError",
			            "この予約を操作する権限がありません。");

			    response.sendRedirect(request.getContextPath()
			            + "/reservations?action=list");
			    return;
			}

			// 予約詳細取得（名前付き）
			Reservation reservation = rs.getReservationForEdit(id);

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
			// 管理者の場合、予約者名を取得
			if (role == 99) {
			    ReservationWithNames details = rs.getReservationDetail(id);
			    request.setAttribute("accountName", details.getName());
			}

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

	//S0010 → S0011 入力チェック・予約登録確認へ
	private void showNewConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		// ① ログイン中のアカウントを取得（予約者IDに使う）
		HttpSession session = request.getSession();
		Account loginAccount = (Account) session.getAttribute("loginAccount");

		// ② 入力値を受け取る（JSPのname属性と同じ名前）
		String roomIdStr = request.getParameter("roomId");
		String dateStr = request.getParameter("reservationDate");
		String startStr = request.getParameter("startTime");
		String endStr = request.getParameter("endTime");
		String attendeesStr = request.getParameter("attendees");
		String purpose = request.getParameter("purpose");
		String note = request.getParameter("note");
		
		if (roomIdStr == null && dateStr == null && startStr == null && endStr == null 
				&& attendeesStr == null && purpose == null && note == null) {
			 Map<String, String> errors = new HashMap<>();
			 errors.put("common", "操作をやり直してください。入力内容が保持されていません。");
		    // JSPに全体エラー用の枠（${errorMessage}など）があるなら、Mapは不要！
		    request.setAttribute("errorMessage", errors);
		    request.getRequestDispatcher("/WEB-INF/views/S0010form.jsp")
		            .forward(request, response);
		    return;
		}	

		// ③ DBを使わない入力チェック（1-1〜1-9・1-11・1-12・1-14〜1-16）
		Map<String, String> errors = ValidationException.validateReservation(
				roomIdStr, dateStr, startStr, endStr, attendeesStr, purpose, note);

		try {
			ReservationService rs = new ReservationService(dataSource);

			// ④-1 会議室の存在確認（会議室IDの形式が正しいときだけ）
			Room room = null;
			if (!errors.containsKey("roomId")) {
				room = rs.findRoomById(Integer.parseInt(roomIdStr));
				if (room == null) {
					errors.put("roomId", "指定された会議室が見つかりません。選択し直してください。");
				}
			}

			// ④-2 1-10 定員超過（会議室が存在し、人数が正しいときだけ）
			if (room != null && !errors.containsKey("attendees")
					&& Integer.parseInt(attendeesStr) > room.getCapacity()) {
				errors.put("attendees", "予約人数が会議室の定員を超えています。");
			}

			// ④-3 1-13 重複予約（会議室・利用日・開始・終了がすべて正しいときだけ）
			if (room != null
					&& !errors.containsKey("reservationDate")
					&& !errors.containsKey("startTime")
					&& !errors.containsKey("endTime")
					&& rs.isOverlapping(room.getRoomId(),
							LocalDate.parse(dateStr),
							LocalTime.parse(startStr),
							LocalTime.parse(endStr)) > 0) {
				errors.put("startTime", "指定した時間帯は既に予約が入っています。");
			}

			// ⑤ エラーがあればS0010へ戻す（送信値を再表示）
			if (!errors.isEmpty()) {
				request.setAttribute("errors", errors);
				request.setAttribute("roomId", roomIdStr);
				request.setAttribute("reservationDate", dateStr);
				request.setAttribute("startTime", startStr);
				request.setAttribute("endTime", endStr);
				request.setAttribute("attendees", attendeesStr);
				request.setAttribute("purpose", purpose);
				request.setAttribute("note", note);
				// 会議室プルダウンを作り直すため、一覧を再取得
				request.setAttribute("rooms", rs.findAllRooms());

				request.getRequestDispatcher("/WEB-INF/views/S0010form.jsp")
						.forward(request, response);
				return;
			}

			// ⑥ チェックOK → 予約情報を1つのオブジェクト(Reservation)にまとめてセッションに保存
			//    reservation_idはAUTO_INCREMENTなので0
			//    account_idは入力値ではなく、ログイン中のアカウントから取る
			Reservation reservation = new Reservation(
					0,
					room.getRoomId(),
					loginAccount.getAccountId(),
					LocalDate.parse(dateStr),
					LocalTime.parse(startStr),
					LocalTime.parse(endStr),
					Integer.parseInt(attendeesStr),
					purpose,
					note);

			session.setAttribute("newReservation", reservation);
			session.setAttribute("newReservationRoom", room); // S0011で会議室名を表示するため

			request.getRequestDispatcher("/WEB-INF/views/S0011formConfirm.jsp")
					.forward(request, response);

		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	//S0011 OK（予約登録）
	private void insert(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		// ① セッションから予約情報を取得
		HttpSession session = request.getSession();
		Reservation reservation = (Reservation) session.getAttribute("newReservation");

		// ② セッションに予約情報がない場合
		if (reservation == null) {
			response.sendRedirect(
					request.getContextPath() + "/reservations?action=new");
			return;
		}

		try {
			ReservationService rs = new ReservationService(dataSource);

			// ③ 登録直前の予約重複チェック
			if (rs.isOverlapping(
					reservation.getRoomId(),
					reservation.getReservationDate(),
					reservation.getStartTime(),
					reservation.getEndTime()) > 0) {

				Map<String, String> errors = new LinkedHashMap<>();

				errors.put("startTime",
						"指定した時間帯は既に予約が入っています。");

				// ④ 入力値をS0010へ戻す
				request.setAttribute("errors", errors);
				request.setAttribute("roomId", String.valueOf(reservation.getRoomId()));
				request.setAttribute("reservationDate", reservation.getReservationDate().toString());
				request.setAttribute("startTime", reservation.getStartTime().toString());
				request.setAttribute("endTime", reservation.getEndTime().toString());
				request.setAttribute("attendees", String.valueOf(reservation.getAttendees()));
				request.setAttribute("purpose", reservation.getPurpose());
				request.setAttribute("note", reservation.getNote());

				// 会議室一覧を再取得
				request.setAttribute("rooms", rs.findAllRooms());

				// ⑤ セッションの登録用データを削除
				session.removeAttribute("newReservation");
				session.removeAttribute("newReservationRoom");

				// S0010へ戻る
				request.getRequestDispatcher(
						"/WEB-INF/views/S0010form.jsp")
						.forward(request, response);

				return;
			}

			// ⑥ 予約登録
			// ⑥ 予約登録
			rs.registerReservation(reservation);

		} catch (SQLException e) {
			throw new ServletException(e);
		}

		// ⑦ 登録成功後、セッションのデータを削除
		session.removeAttribute("newReservation");
		session.removeAttribute("newReservationRoom");

		// ダッシュボードへ
		response.sendRedirect(request.getContextPath() + "/dashboard");
	}

	// S0011 キャンセル（S0010へ戻る）
	private void showNewBack(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

		// ① セッションを取得
		HttpSession session = request.getSession(false);

		// ② セッションから予約情報を取得
		Reservation reservation = null;

		if (session != null) {
			reservation = (Reservation) session.getAttribute("newReservation");
		}

		try {
			ReservationService rs = new ReservationService(dataSource);

			// ③ 予約情報が存在する場合、入力値を復元
			if (reservation != null) {

				request.setAttribute("roomId",
						String.valueOf(reservation.getRoomId()));
				request.setAttribute("reservationDate",
						reservation.getReservationDate().toString());
				request.setAttribute("startTime",
						reservation.getStartTime().toString());
				request.setAttribute("endTime",
						reservation.getEndTime().toString());
				request.setAttribute("attendees",
						String.valueOf(reservation.getAttendees()));
				request.setAttribute("purpose",
						reservation.getPurpose());
				request.setAttribute("note",
						reservation.getNote());

			} else {
				// 予約情報がない場合、利用日の初期値を本日にする
				request.setAttribute(
						"reservationDate", LocalDate.now().toString());
			}

			// ④ 会議室一覧を再取得
			request.setAttribute("rooms", rs.findAllRooms());

		} catch (SQLException e) {
			throw new ServletException(e);
		}

		// ⑤ セッションの登録用データを削除
		if (session != null) {
			session.removeAttribute("newReservation");
			session.removeAttribute("newReservationRoom");
		}

		// ⑥ S0010へ戻る
		request.getRequestDispatcher("/WEB-INF/views/S0010form.jsp")
				.forward(request, response);
	}

	private void showEditConfirm(HttpServletRequest request,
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

	    ReservationService rs = new ReservationService(dataSource);

	    // 予約ID取得
	    int id;

	    try {
	        id = Integer.parseInt(request.getParameter("reservationId"));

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
	        Integer ownerId = rs.checkOwner(id);

	        // 予約が存在しない場合
	        if (ownerId == null) {
	            session.setAttribute("detailError",
	                    "指定された予約が見つかりません。一覧から選び直してください。");

	            response.sendRedirect(request.getContextPath()
	                    + "/reservations?action=list");
	            return;
	        }

	        // 予約者または管理者のみ編集可能
	        if (!ownerId.equals(loginId) && role != 99) {
	            session.setAttribute("detailError",
	                    "この予約を操作する権限がありません。");

	            response.sendRedirect(request.getContextPath()
	                    + "/reservations?action=list");
	            return;
	        }

	        // 全エラーを保存
	        Map<String, String> errors = new LinkedHashMap<>();

	        // 基本入力チェック
	        try {
	            ValidationException.validateEdit(request);
	        } catch (ValidationException e) {
	            errors.putAll(e.getErrors());
	        }

	        // 入力値取得
	        int roomId = 0;
	        int attendees = 0;
	        LocalDate date = null;
	        LocalTime start = null;
	        LocalTime end = null;

	        // 基本チェックでエラーがない項目だけ変換
	        if (!errors.containsKey("roomId")) {
	        	try {
	                roomId = Integer.parseInt(request.getParameter("roomId"));
	            } catch (NumberFormatException | NullPointerException e) {
	                errors.put("roomId", "会議室を正しく選択してください。");
	            }
	        }

	        if (!errors.containsKey("attendees")) {
	            try {
	                attendees = Integer.parseInt(request.getParameter("attendees"));
	            } catch (NumberFormatException | NullPointerException e) {
	                errors.put("attendees", "予約人数は数値で入力してください。");
	            }
	        }

	        if (!errors.containsKey("reservationDate")) {
	            try {
	                date = LocalDate.parse(request.getParameter("reservationDate"));
	            } catch (java.time.format.DateTimeParseException |
	                     NullPointerException e) {
	                errors.put("reservationDate", "利用日を正しい形式で入力してください。");
	            }
	        }

	        if (!errors.containsKey("startTime")) {
	            try {
	                start = LocalTime.parse(request.getParameter("startTime"));
	            } catch (java.time.format.DateTimeParseException |
	                     NullPointerException e) {
	                errors.put("startTime", "時刻を正しい形式で入力してください。");
	            }
	        }

	        if (!errors.containsKey("endTime")) {
	            try {
	                end = LocalTime.parse(request.getParameter("endTime"));
	            } catch (java.time.format.DateTimeParseException |
	                     NullPointerException e) {
	                errors.put("endTime", "時刻を正しい形式で入力してください。");
	            }
	        }

	        // 会議室存在チェック
	        Room room = null;

	        if (!errors.containsKey("roomId")) {
	            room = rs.findRoomById(roomId);

	            if (room == null) {
	                errors.put("roomId", "会議室が存在しません。");
	            }
	        }

	        // 定員チェック
	        if (room != null && !errors.containsKey("attendees")
	                && attendees > room.getCapacity()) {

	            errors.put("attendees",
	                    "利用人数が会議室の定員を超えています。");
	        }

	        // 予約重複チェック
	        if (room != null
	                && date != null
	                && start != null
	                && end != null
	                && !errors.containsKey("endTime")) {

	            int overlap = rs.isOverlappingExcept(
	                    id, roomId, date, start, end);

	            if (overlap > 0) {
	                errors.put("time",
	                        "指定された時間帯は既に予約されています。");
	            }
	        }

	        // エラーがあればまとめて返す
	        if (!errors.isEmpty()) {
	            throw new ValidationException(errors);
	        }

	        // 予約オブジェクト作成
	        Reservation reservation = new Reservation(
	                id,
	                roomId,
	                ownerId,
	                date,
	                start,
	                end,
	                attendees,
	                request.getParameter("purpose"),
	                request.getParameter("note")
	        );

	        // セッションに編集内容保存
	        session.setAttribute("editReservation", reservation);

	        // S0024へデータを渡す
	        request.setAttribute("reservation", reservation);
	        request.setAttribute("room", room);
	        
	     // 管理者の場合、元の予約者名を表示
	        if (role == 99) {
	            ReservationWithNames details = rs.getReservationDetail(id);
	            request.setAttribute("accountName", details.getName());
	        }

	        // S0024へ遷移
	        request.getRequestDispatcher(
	                "/WEB-INF/views/S0024editConfirm.jsp")
	                .forward(request, response);

	    } catch (ValidationException e) {

	        // 全エラーをS0023へ渡す
	        request.setAttribute("errors", e.getErrors());

	        try {
	            request.setAttribute("reservation",
	                    rs.getReservationForEdit(id));

	            request.setAttribute("rooms",
	                    rs.findAllRooms());

	        } catch (SQLException ex) {
	            throw new ServletException(ex);
	        }

	        // S0023へ戻る
	        request.getRequestDispatcher(
	                "/WEB-INF/views/S0023edit.jsp")
	                .forward(request, response);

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
=======
        Map<String, String> error =
                ValidationException.S0020error(
                        startDateStr, endDateStr);
>>>>>>> d3b9eef9797926259773a3a42ea608e56dad2e1b

        if (!error.isEmpty()) {

            request.setAttribute("error", error);

            showSearch(request, response);
            return;
        }

        int roomId = 0;
        LocalDate startDate = null;
        LocalDate endDate = null;
        int accountId = 0;

        Account loginUser =
                (Account) session.getAttribute("loginAccount");

        int role = loginUser.getRole();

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

        try {
            ReservationService reservationService =
                    new ReservationService(dataSource);

            List<ReservationWithNames> ReservationWithNamesList =
                    reservationService.findBySerach(
                            roomId,
                            startDate,
                            endDate,
                            accountId);

            if (ReservationWithNamesList == null ||
                    ReservationWithNamesList.isEmpty()) {

                request.setAttribute(
                        "errorMessage",
                        "検索結果がございません！");

            } else {

                request.setAttribute(
                        "ReservationWithNames",
                        ReservationWithNamesList);
            }

            String detailError =
                    (String) session.getAttribute("detailError");

            if (detailError != null) {

                request.setAttribute(
                        "detailError", detailError);

                session.removeAttribute("detailError");
            }

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0021list.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // ==============================
    // S0022 予約詳細
    // ==============================

    private void showDetail(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("loginAccount") instanceof Account)) {

            response.sendRedirect(
                    request.getContextPath() + "/login");
            return;
        }

        // 元の画面を保存
        String returnPage =
                request.getParameter("returnPage");

        if ("dashboard".equals(returnPage) ||
                "list".equals(returnPage)) {

            session.setAttribute("returnPage", returnPage);
        }

        Account loginAccount =
                (Account) session.getAttribute("loginAccount");

        int loginId = loginAccount.getAccountId();
        int role = loginAccount.getRole();

        int id;

        try {
            id = Integer.parseInt(
                    request.getParameter("id"));

            if (id <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            session.setAttribute(
                    "detailError",
                    "指定された予約が見つかりません。一覧から選び直してください。");

            response.sendRedirect(
                    request.getContextPath()
                    + "/reservations?action=list");
            return;
        }

        try {
            ReservationService rs =
                    new ReservationService(dataSource);

            ReservationWithNames reservation =
                    rs.getReservationDetail(id);

            if (reservation == null) {

                session.setAttribute(
                        "detailError",
                        "指定された予約が見つかりません。一覧から選び直してください。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");
                return;
            }

            boolean canEdit =
                    reservation.getAccountId() == loginId ||
                    role == 99;

            request.setAttribute(
                    "reservation", reservation);

            request.setAttribute(
                    "canEdit", canEdit);

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0022detail.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // ==============================
    // S0023 予約編集
    // ==============================

    private void showEdit(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("loginAccount") instanceof Account)) {

            response.sendRedirect(
                    request.getContextPath() + "/login");
            return;
        }

        Account loginAccount =
                (Account) session.getAttribute("loginAccount");

        int loginId = loginAccount.getAccountId();
        int role = loginAccount.getRole();

        int id;

        try {
            id = Integer.parseInt(
                    request.getParameter("id"));

            if (id <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            session.setAttribute(
                    "detailError",
                    "指定された予約が見つかりません。一覧から選び直してください。");

            response.sendRedirect(
                    request.getContextPath()
                    + "/reservations?action=list");
            return;
        }

        try {
            ReservationService rs =
                    new ReservationService(dataSource);

            Integer ownerId = rs.checkOwner(id);

            if (ownerId == null) {

                session.setAttribute(
                        "detailError",
                        "指定された予約が見つかりません。一覧から選び直してください。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");
                return;
            }

            if (!ownerId.equals(loginId) && role != 99) {

                session.setAttribute(
                        "detailError",
                        "この予約を操作する権限がありません。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");
                return;
            }

            Reservation reservation =
                    rs.getReservationForEdit(id);

            if (reservation == null) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");
                return;
            }

            // 編集画面の直前の画面を保存
            String editSource =
                    request.getParameter("editSource");

            if ("detail".equals(editSource)) {

                session.setAttribute(
                        "editSource", "detail");

                session.setAttribute(
                        "detailReservationId", id);

            } else {

                session.setAttribute(
                        "editSource", "list");

                session.removeAttribute("detailReservationId");
            }

            // 元の画面を保存
            String returnPage =
                    request.getParameter("returnPage");

            if ("dashboard".equals(returnPage) ||
                    "list".equals(returnPage)) {

                session.setAttribute(
                        "returnPage", returnPage);
            }

            request.setAttribute(
                    "reservation", reservation);

            request.setAttribute(
                    "rooms", rs.findAllRooms());

            if (role == 99) {

                ReservationWithNames details =
                        rs.getReservationDetail(id);

                request.setAttribute(
                        "accountName", details.getName());
            }

            session.removeAttribute("editReservation");

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0023edit.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // ==============================
    // S0025 予約削除確認
    // ==============================

    private void showDelConfirm(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("loginAccount") instanceof Account)) {

            response.sendRedirect(
                    request.getContextPath() + "/login");
            return;
        }

        Account loginAccount =
                (Account) session.getAttribute("loginAccount");

        int loginId = loginAccount.getAccountId();
        int role = loginAccount.getRole();

        int id;

        try {
            id = Integer.parseInt(
                    request.getParameter("id"));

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

            Integer ownerId = rs.checkOwner(id);

            if (ownerId == null) {

                session.setAttribute(
                        "detailError",
                        "指定された予約が見つかりません。一覧から選び直してください。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");
                return;
            }

            if (!ownerId.equals(loginId) && role != 99) {

                session.setAttribute(
                        "detailError",
                        "この予約を操作する権限がありません。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");
                return;
            }

            Reservation reservation =
                    rs.getReservationForEdit(id);

            if (reservation == null) {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "予約が存在しません。");
                return;
            }

            // 削除確認画面の直前の画面を保存
            String editSource =
                    request.getParameter("editSource");

            if ("detail".equals(editSource)) {

                session.setAttribute(
                        "editSource", "detail");

                session.setAttribute(
                        "detailReservationId", id);

            } else {

                session.setAttribute(
                        "editSource", "list");

                session.removeAttribute("detailReservationId");
            }

            String returnPage =
                    request.getParameter("returnPage");

            if ("dashboard".equals(returnPage) ||
                    "list".equals(returnPage)) {

                session.setAttribute(
                        "returnPage", returnPage);
            }

            request.setAttribute(
                    "reservation", reservation);

            Room room =
                    rs.findRoomById(reservation.getRoomId());

            request.setAttribute("room", room);

            if (role == 99) {

                ReservationWithNames details =
                        rs.getReservationDetail(id);

                request.setAttribute(
                        "accountName", details.getName());
            }

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0025deleteConfirm.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // ==============================
    // キャンセル処理
    // ==============================

    private void cancelReservation(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("loginAccount") instanceof Account)) {

            response.sendRedirect(
                    request.getContextPath() + "/login");
            return;
        }

        String returnPage =
                (String) session.getAttribute("returnPage");

        String editSource =
                (String) session.getAttribute("editSource");

        Object detailId =
                session.getAttribute("detailReservationId");

        String from =
                request.getParameter("from");

        // 編集・削除画面からキャンセル
        if ("edit".equals(from) ||
                "delete".equals(from)) {

            session.removeAttribute("editReservation");
            session.removeAttribute("editSource");
            session.removeAttribute("detailReservationId");

            // 詳細画面から来た場合
            if ("detail".equals(editSource) &&
                    detailId != null) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=detail&id="
                        + detailId);

                return;
            }
        }

        // 詳細画面からキャンセル
        // または一覧から直接編集・削除した場合
        session.removeAttribute("returnPage");
        session.removeAttribute("editSource");
        session.removeAttribute("detailReservationId");

        if ("dashboard".equals(returnPage)) {

            response.sendRedirect(
                    request.getContextPath() + "/dashboard");

        } else {

            response.sendRedirect(
                    request.getContextPath()
                    + "/reservations?action=list");
        }
    }

    // ==============================
    // POST
    // ==============================

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "";
        }

        switch (action) {

            case "newConfirm" ->
                    showNewConfirm(request, response);

            case "insert" ->
                    insert(request, response);

            case "newBack" ->
                    showNewBack(request, response);

            case "editConfirm" ->
                    showEditConfirm(request, response);

            case "update" ->
                    update(request, response);

            case "editBack" ->
                    showEditBack(request, response);

            case "delete" ->
                    delete(request, response);

            default -> {
            }
        }
    }

    // ==============================
    // S0010 → S0011 予約登録確認
    // ==============================

    private void showNewConfirm(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Account loginAccount =
                (Account) session.getAttribute("loginAccount");

        String roomIdStr =
                request.getParameter("roomId");

        String dateStr =
                request.getParameter("reservationDate");

        String startStr =
                request.getParameter("startTime");

        String endStr =
                request.getParameter("endTime");

        String attendeesStr =
                request.getParameter("attendees");

        String purpose =
                request.getParameter("purpose");

        String note =
                request.getParameter("note");

        Map<String, String> errors =
                ValidationException.validateReservation(
                        roomIdStr,
                        dateStr,
                        startStr,
                        endStr,
                        attendeesStr,
                        purpose,
                        note);

        try {
            ReservationService rs =
                    new ReservationService(dataSource);

            Room room = null;

            // 会議室存在チェック
            if (!errors.containsKey("roomId")) {

                room = rs.findRoomById(
                        Integer.parseInt(roomIdStr));

                if (room == null) {

                    errors.put(
                            "roomId",
                            "指定された会議室が見つかりません。選択し直してください。");
                }
            }

            // 定員チェック
            if (room != null &&
                    !errors.containsKey("attendees") &&
                    Integer.parseInt(attendeesStr)
                            > room.getCapacity()) {

                errors.put(
                        "attendees",
                        "予約人数が会議室の定員を超えています。");
            }

            // 重複予約チェック
            if (room != null &&
                    !errors.containsKey("reservationDate") &&
                    !errors.containsKey("startTime") &&
                    !errors.containsKey("endTime") &&
                    rs.isOverlapping(
                            room.getRoomId(),
                            LocalDate.parse(dateStr),
                            LocalTime.parse(startStr),
                            LocalTime.parse(endStr)) > 0) {

                errors.put(
                        "startTime",
                        "指定した時間帯は既に予約が入っています。");
            }

            if (!errors.isEmpty()) {

                request.setAttribute("errors", errors);

                request.setAttribute(
                        "roomId", roomIdStr);

                request.setAttribute(
                        "reservationDate", dateStr);

                request.setAttribute(
                        "startTime", startStr);

                request.setAttribute(
                        "endTime", endStr);

                request.setAttribute(
                        "attendees", attendeesStr);

                request.setAttribute(
                        "purpose", purpose);

                request.setAttribute(
                        "note", note);

                request.setAttribute(
                        "rooms", rs.findAllRooms());

                request.getRequestDispatcher(
                        "/WEB-INF/views/S0010form.jsp")
                        .forward(request, response);

                return;
            }

            Reservation reservation =
                    new Reservation(
                            0,
                            room.getRoomId(),
                            loginAccount.getAccountId(),
                            LocalDate.parse(dateStr),
                            LocalTime.parse(startStr),
                            LocalTime.parse(endStr),
                            Integer.parseInt(attendeesStr),
                            purpose,
                            note);

            session.setAttribute(
                    "newReservation", reservation);

            session.setAttribute(
                    "newReservationRoom", room);

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0011formConfirm.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // ==============================
    // S0011 予約登録
    // ==============================

    private void insert(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Reservation reservation =
                (Reservation) session.getAttribute("newReservation");

        if (reservation == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/reservations?action=new");

            return;
        }

        try {
            ReservationService rs =
                    new ReservationService(dataSource);

            if (rs.isOverlapping(
                    reservation.getRoomId(),
                    reservation.getReservationDate(),
                    reservation.getStartTime(),
                    reservation.getEndTime()) > 0) {

                Map<String, String> errors =
                        new LinkedHashMap<>();

                errors.put(
                        "startTime",
                        "指定した時間帯は既に予約が入っています。");

                request.setAttribute("errors", errors);

                request.setAttribute(
                        "roomId",
                        String.valueOf(reservation.getRoomId()));

                request.setAttribute(
                        "reservationDate",
                        reservation.getReservationDate().toString());

                request.setAttribute(
                        "startTime",
                        reservation.getStartTime().toString());

                request.setAttribute(
                        "endTime",
                        reservation.getEndTime().toString());

                request.setAttribute(
                        "attendees",
                        String.valueOf(reservation.getAttendees()));

                request.setAttribute(
                        "purpose", reservation.getPurpose());

                request.setAttribute(
                        "note", reservation.getNote());

                request.setAttribute(
                        "rooms", rs.findAllRooms());

                session.removeAttribute("newReservation");
                session.removeAttribute("newReservationRoom");

                request.getRequestDispatcher(
                        "/WEB-INF/views/S0010form.jsp")
                        .forward(request, response);

                return;
            }

            rs.registerReservation(reservation);

        } catch (SQLException e) {
            throw new ServletException(e);
        }

        session.removeAttribute("newReservation");
        session.removeAttribute("newReservationRoom");

        response.sendRedirect(
                request.getContextPath() + "/dashboard");
    }

    // ==============================
    // S0011 キャンセル
    // ==============================

    private void showNewBack(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        Reservation reservation = null;

        if (session != null) {

            reservation =
                    (Reservation) session.getAttribute("newReservation");
        }

        try {
            ReservationService rs =
                    new ReservationService(dataSource);

            if (reservation != null) {

                request.setAttribute(
                        "roomId",
                        String.valueOf(reservation.getRoomId()));

                request.setAttribute(
                        "reservationDate",
                        reservation.getReservationDate().toString());

                request.setAttribute(
                        "startTime",
                        reservation.getStartTime().toString());

                request.setAttribute(
                        "endTime",
                        reservation.getEndTime().toString());

                request.setAttribute(
                        "attendees",
                        String.valueOf(reservation.getAttendees()));

                request.setAttribute(
                        "purpose",
                        reservation.getPurpose());

                request.setAttribute(
                        "note",
                        reservation.getNote());

            } else {

                request.setAttribute(
                        "reservationDate",
                        LocalDate.now().toString());
            }

            request.setAttribute(
                    "rooms", rs.findAllRooms());

        } catch (SQLException e) {
            throw new ServletException(e);
        }

        if (session != null) {

            session.removeAttribute("newReservation");
            session.removeAttribute("newReservationRoom");
        }

        request.getRequestDispatcher(
                "/WEB-INF/views/S0010form.jsp")
                .forward(request, response);
    }

    // ==============================
    // S0024 編集確認
    // ==============================

    private void showEditConfirm(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("loginAccount") instanceof Account)) {

            response.sendRedirect(
                    request.getContextPath() + "/login");

            return;
        }

        Account loginAccount =
                (Account) session.getAttribute("loginAccount");

        int loginId = loginAccount.getAccountId();
        int role = loginAccount.getRole();

        ReservationService rs =
                new ReservationService(dataSource);

        int id;

        try {
            id = Integer.parseInt(
                    request.getParameter("reservationId"));

            if (id <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            session.setAttribute(
                    "detailError",
                    "指定された予約が見つかりません。一覧から選び直してください。");

            response.sendRedirect(
                    request.getContextPath()
                    + "/reservations?action=list");

            return;
        }

        try {
            Integer ownerId = rs.checkOwner(id);

            if (ownerId == null) {

                session.setAttribute(
                        "detailError",
                        "指定された予約が見つかりません。一覧から選び直してください。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");

                return;
            }

            if (!ownerId.equals(loginId) && role != 99) {

                session.setAttribute(
                        "detailError",
                        "この予約を操作する権限がありません。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");

                return;
            }

            Map<String, String> errors =
                    new LinkedHashMap<>();

            try {
                ValidationException.validateEdit(request);

            } catch (ValidationException e) {

                errors.putAll(e.getErrors());
            }

            int roomId = 0;
            int attendees = 0;

            LocalDate date = null;
            LocalTime start = null;
            LocalTime end = null;

            // 会議室ID
            if (!errors.containsKey("roomId")) {

                try {
                    roomId = Integer.parseInt(
                            request.getParameter("roomId"));

                } catch (NumberFormatException |
                        NullPointerException e) {

                    errors.put(
                            "roomId",
                            "会議室を正しく選択してください。");
                }
            }

            // 予約人数
            if (!errors.containsKey("attendees")) {

                try {
                    attendees = Integer.parseInt(
                            request.getParameter("attendees"));

                } catch (NumberFormatException |
                        NullPointerException e) {

                    errors.put(
                            "attendees",
                            "予約人数は数値で入力してください。");
                }
            }

            // 利用日
            if (!errors.containsKey("reservationDate")) {

                try {
                    date = LocalDate.parse(
                            request.getParameter("reservationDate"));

                } catch (java.time.format.DateTimeParseException |
                        NullPointerException e) {

                    errors.put(
                            "reservationDate",
                            "利用日を正しい形式で入力してください。");
                }
            }

            // 開始時刻
            if (!errors.containsKey("startTime")) {

                try {
                    start = LocalTime.parse(
                            request.getParameter("startTime"));

                } catch (java.time.format.DateTimeParseException |
                        NullPointerException e) {

                    errors.put(
                            "startTime",
                            "時刻を正しい形式で入力してください。");
                }
            }

            // 終了時刻
            if (!errors.containsKey("endTime")) {

                try {
                    end = LocalTime.parse(
                            request.getParameter("endTime"));

                } catch (java.time.format.DateTimeParseException |
                        NullPointerException e) {

                    errors.put(
                            "endTime",
                            "時刻を正しい形式で入力してください。");
                }
            }

            Room room = null;

            // 会議室存在チェック
            if (!errors.containsKey("roomId")) {

                room = rs.findRoomById(roomId);

                if (room == null) {

                    errors.put(
                            "roomId",
                            "会議室が存在しません。");
                }
            }

            // 定員チェック
            if (room != null &&
                    !errors.containsKey("attendees") &&
                    attendees > room.getCapacity()) {

                errors.put(
                        "attendees",
                        "利用人数が会議室の定員を超えています。");
            }

            // 重複予約チェック
            if (room != null &&
                    date != null &&
                    start != null &&
                    end != null &&
                    !errors.containsKey("endTime")) {

                int overlap = rs.isOverlappingExcept(
                        id,
                        roomId,
                        date,
                        start,
                        end);

                if (overlap > 0) {

                    errors.put(
                            "time",
                            "指定された時間帯は既に予約されています。");
                }
            }

            if (!errors.isEmpty()) {

                throw new ValidationException(errors);
            }

            Reservation reservation =
                    new Reservation(
                            id,
                            roomId,
                            ownerId,
                            date,
                            start,
                            end,
                            attendees,
                            request.getParameter("purpose"),
                            request.getParameter("note"));

            session.setAttribute(
                    "editReservation", reservation);

            request.setAttribute(
                    "reservation", reservation);

            request.setAttribute(
                    "room", room);

            if (role == 99) {

                ReservationWithNames details =
                        rs.getReservationDetail(id);

                request.setAttribute(
                        "accountName", details.getName());
            }

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0024editConfirm.jsp")
                    .forward(request, response);

        } catch (ValidationException e) {

            request.setAttribute(
                    "errors", e.getErrors());

            try {
                request.setAttribute(
                        "reservation",
                        rs.getReservationForEdit(id));

                request.setAttribute(
                        "rooms",
                        rs.findAllRooms());

            } catch (SQLException ex) {

                throw new ServletException(ex);
            }

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0023edit.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(e);
        }
    }

    // ==============================
    // S0024 更新処理
    // ==============================

    private void update(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        Account loginAccount =
                (Account) session.getAttribute("loginAccount");

        int loginId = loginAccount.getAccountId();
        int role = loginAccount.getRole();

        Reservation reservation =
                (Reservation) session.getAttribute("editReservation");

        if (reservation == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/reservations?action=list");

            return;
        }

        try {
            ReservationService rs =
                    new ReservationService(dataSource);

            Integer ownerId =
                    rs.checkOwner(reservation.getReservationId());

            if (ownerId == null) {

                session.setAttribute(
                        "detailError",
                        "指定された予約が見つかりません。一覧から選び直してください。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");

                return;
            }

            if (!ownerId.equals(loginId) && role != 99) {

                session.setAttribute(
                        "detailError",
                        "この予約を操作する権限がありません。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");

                return;
            }

            var room =
                    rs.findRoomById(reservation.getRoomId());

            if (room == null ||
                    reservation.getAttendees() > room.getCapacity()) {

                throw new ValidationException(
                        "会議室または利用人数を確認してください。");
            }

            int overlap = rs.isOverlappingExcept(
                    reservation.getReservationId(),
                    reservation.getRoomId(),
                    reservation.getReservationDate(),
                    reservation.getStartTime(),
                    reservation.getEndTime());

            if (overlap > 0) {

                throw new ValidationException(
                        "指定された時間帯は既に予約されています。");
            }

            rs.updateReservation(reservation);

            session.removeAttribute("editReservation");

            response.sendRedirect(
                    request.getContextPath() + "/dashboard");

        } catch (ValidationException e) {

            request.setAttribute(
                    "errors", e.getErrors());

            request.setAttribute(
                    "reservation", reservation);

            try {
                ReservationService rs2 =
                        new ReservationService(dataSource);

                Room room =
                        rs2.findRoomById(reservation.getRoomId());

                request.setAttribute(
                        "room", room);

                request.setAttribute(
                        "rooms", rs2.findAllRooms());

            } catch (SQLException ex) {

                throw new ServletException(ex);
            }

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0023edit.jsp")
                    .forward(request, response);

            return;

        } catch (SQLException e) {

            throw new ServletException(e);
        }
    }

    // ==============================
    // S0024 → S0023 戻る
    // ==============================

    private void showEditBack(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        Account loginAccount =
                (Account) session.getAttribute("loginAccount");

        int loginId = loginAccount.getAccountId();
        int role = loginAccount.getRole();

        Reservation reservation =
                (Reservation) session.getAttribute("editReservation");

        if (reservation == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/reservations?action=list");

            return;
        }

        try {
            ReservationService rs =
                    new ReservationService(dataSource);

            Integer ownerId =
                    rs.checkOwner(reservation.getReservationId());

            if (ownerId == null ||
                    (!ownerId.equals(loginId) && role != 99)) {

                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN);

                return;
            }

            request.setAttribute(
                    "reservation", reservation);

            request.setAttribute(
                    "rooms", rs.findAllRooms());

            request.getRequestDispatcher(
                    "/WEB-INF/views/S0023edit.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(e);
        }
    }

    // ==============================
    // S0025 予約削除
    // ==============================

    private void delete(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !(session.getAttribute("loginAccount") instanceof Account)) {

            response.sendRedirect(
                    request.getContextPath() + "/login");

            return;
        }

        Account loginAccount =
                (Account) session.getAttribute("loginAccount");

        int loginId = loginAccount.getAccountId();
        int role = loginAccount.getRole();

        int id;

        try {
            id = Integer.parseInt(
                    request.getParameter("reservationId"));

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

            Integer ownerId = rs.checkOwner(id);

            if (ownerId == null) {

                session.setAttribute(
                        "detailError",
                        "指定された予約が見つかりません。一覧から選び直してください。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");

                return;
            }

            if (!ownerId.equals(loginId) && role != 99) {

                session.setAttribute(
                        "detailError",
                        "この予約を操作する権限がありません。");

                response.sendRedirect(
                        request.getContextPath()
                        + "/reservations?action=list");

                return;
            }

            rs.deleteReservation(id);

            response.sendRedirect(
                    request.getContextPath() + "/dashboard");

        } catch (SQLException e) {

            throw new ServletException(e);
        }
    }
}