package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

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

		//この部分のactionは、new(新規登録）S0010
		switch (action) {

		case "new":
			//処理
			return;

		//この部分のactionは、検索結果S002に飛ぶための部分！
		case "search":
			request.getRequestDispatcher("/WEB-INF/views/S0020search.jsp").forward(request, response);
			return;

		//actionの分岐先は、（S0021)の検索結果画面に遷移させる部分！
		case "list":

			//入力された値を受け取る！
			String roomName = request.getParameter("roomName");
			String startDateStr = request.getParameter("startDate");
			String endDateStr = request.getParameter("endDate");
			String name = request.getParameter("name");

			//次は日チェックを行い、エラー制約をつける！
			//日程範囲を扱えるようにするため、初期化を行う
			LocalDate startDate = LocalDate.parse(startDateStr);
			LocalDate endDate = LocalDate.parse(endDateStr);

			//全ての項目が入力され、整合性を保つ場合！
			if (startDate != null && endDate != null && startDate.isAfter(endDate)) {
				request.setAttribute("", "");
				request.getRequestDispatcher("").forward(request, response);
				return;
			}

			try {
				//S0020～S0021に該当するサービスの呼び出しを行う
				ReservationService rs = new ReservationService(dataSource);

				//該当するメソッドを呼び出す！-ちなみにrservationWithNames型を呼び出す！
				//リストの呼び出す名前は、リスト元の名前と同じ名前にする！

				//これの結果をrequst.Dispatcherして、結果画面に遷移する！

				request.getRequestDispatcher("/WEB-INF/views/S0021list.jsp").forward(request, response);
				return;

			} catch (SQLException e) {
				throw new ServletException(e);
			}

		case "detail":
			//処理
			return;

		case "edit":
			//処理
			return;

		case "delConfirm":
			//処理
			return;

		//どの処理にも該当しない
		default:
			break;

		}

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//Postもactionの初期化を行う必要がある！
		String action = request.getParameter("action");

		switch (action) {

		case "newConfirm":
			//S0011-
			return;

		case "insert":
			//S0011
			return;

		case "newBack":
			//S0011
			return;

		case "editConfirm":
			//S0024
			return;

		case "update":
			//S0024
			return;

		case "editBack":
			//S0024
			return;

		case "delete":
			//S0025
			return;

		default:
			break;

		}

		request.getRequestDispatcher("").forward(request, response);

	}

}
