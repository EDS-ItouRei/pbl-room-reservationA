package servlet;

import java.io.IOException;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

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

		request.getRequestDispatcher("/WEB-INF/views/S0020search.jsp")
				.forward(request, response);
	}

	//S0021 予約検索結果一覧
	private void showList(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {
	}

	//S0022 予約詳細
	private void showDetail(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
	}

	//S0023
	private void showEdit(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理
	}

	//S0025
	private void showDelConfirm(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//処理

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

	}

	private void update(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

	}

	private void showEditBack(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

	}

	private void delete(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {

	}

}
