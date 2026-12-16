package exception;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;

public class ValidationException extends Exception {

	private static final long serialVersionUID = 1L;

	private final Map<String, String> errors;

	public ValidationException(String message) {
		super(message);

		this.errors = new LinkedHashMap<>();
		this.errors.put("general", message);
	}

	public ValidationException(Map<String, String> errors) {
		super("入力内容に誤りがあります。");

		this.errors = new LinkedHashMap<>(errors);
	}

	public Map<String, String> getErrors() {
		return Collections.unmodifiableMap(errors);
	}

	// S0010 予約登録 入力チェック
	public static Map<String, String> validateReservation(
			String roomIdStr, String dateStr, String startStr, String endStr,
			String attendeesStr, String purpose, String note) {

		Map<String, String> errors = new LinkedHashMap<>();

		// 会議室 
		// 1-1 未選択
		if (roomIdStr == null || roomIdStr.isBlank()) {
			errors.put("roomId", "会議室を選択してください。");
			// 選択された会議室が存在しない場合 
		} else if (!roomIdStr.matches("\\d{1,9}")) {
			errors.put("roomId", "会議室を正しく選択してください。");
		}

		// 利用日 
		LocalDate date = null;
		// 1-2 未入力
		if (dateStr == null || dateStr.isBlank()) {
			errors.put("reservationDate", "利用日を入力してください。");
		} else {
			try {
				// LocalDate型の〇月〇日という形式に変換
				date = LocalDate.parse(dateStr);
				// 1-3 日付として不正ではないかどうか形式チェック(2/30など)
			} catch (DateTimeParseException e) {
				errors.put("reservationDate", "利用日を正しい形式で入力してください。");
			}
		}

		// 開始時刻 
		LocalTime start = null;
		// 1-4 未入力
		if (startStr == null || startStr.isBlank()) {
			errors.put("startTime", "開始時刻を入力してください。");
		} else {
			try {
				start = LocalTime.parse(startStr);
			} catch (DateTimeParseException e) {
				errors.put("startTime", "時刻を正しい形式で入力してください。");
			}
		}

		// 終了時刻 
		LocalTime end = null;
		// 1-4 未入力
		if (endStr == null || endStr.isBlank()) {
			errors.put("endTime", "終了時刻を入力してください。");
		} else {
			try {
				end = LocalTime.parse(endStr);
			} catch (DateTimeParseException e) {
				errors.put("endTime", "時刻を正しい形式で入力してください。");
			}
		}

		// 1-6 終了時刻が開始時刻以下（同時刻を含む）※両方が正しい時刻のときだけ
		if (start != null && end != null && !end.isAfter(start)) {
			errors.put("endTime", "終了時刻は開始時刻より後にしてください。");
		}

		// 1-14 過去日 ※利用日が正しい日付のとき
		LocalDate today = LocalDate.now();
		if (date != null && date.isBefore(today)) {
			errors.put("reservationDate", "過去の日付は予約できません。");
		}
		// 1-15 当日で、開始時刻が現在時刻より前
		else if (date != null && date.isEqual(today)
				&& start != null && start.isBefore(LocalTime.now())) {
			errors.put("startTime", "本日の予約は、現在時刻より後の開始時刻を指定してください。");
		}

		// 予約人数 
		// 1-7 未入力
		if (attendeesStr == null || attendeesStr.isBlank()) {
			errors.put("attendees", "予約人数を入力してください。");
		} else {
			try {
				int attendees = Integer.parseInt(attendeesStr);
				// 1-9 0以下
				if (attendees <= 0) {
					errors.put("attendees", "予約人数は1以上で入力してください。");
				}
				// 1-8 数値以外
			} catch (NumberFormatException e) {
				errors.put("attendees", "予約人数は数値で入力してください。");
			}
		}

		// 件名
		// 1-11 未入力
		if (purpose == null || purpose.isBlank()) {
			errors.put("purpose", "件名を入力してください。");
			// 1-12 100文字超
		} else if (purpose.length() > 100) {
			errors.put("purpose", "件名は100文字以内で入力してください。");
		}

		// 備考
		// 1-16 400文字超
		if (note != null && note.length() > 400) {
			errors.put("note", "備考は400文字以内で入力してください。");
		}

		return errors;
	}

	// S0023 予約編集入力チェック
	// S0023 予約編集入力チェック
	public static void validateEdit(HttpServletRequest request)
			throws ValidationException {

		Map<String, String> errors = new LinkedHashMap<>();

	    String roomId = request.getParameter("roomId");
	    String date = request.getParameter("reservationDate");
	    String start = request.getParameter("startTime");
	    String end = request.getParameter("endTime");
	    String attendees = request.getParameter("attendees");
	    String purpose = request.getParameter("purpose");
	    String note = request.getParameter("note");

	    // 会議室チェック
	    if (roomId == null || roomId.isBlank()) {
	        errors.put("roomId", "会議室を選択してください。");
	    } else {
	        try {
	            if (Integer.parseInt(roomId) <= 0) {
	                errors.put("roomId", "会議室を正しく選択してください。");
	            }
	        } catch (NumberFormatException e) {
	            errors.put("roomId", "会議室を正しく選択してください。");
	        }
	    }

	    // 利用日チェック
	    LocalDate reservationDate = null;

	    if (date == null || date.isBlank()) {
	        errors.put("reservationDate", "利用日を入力してください。");
	    } else {
	        try {
	            reservationDate = LocalDate.parse(date);

	            if (reservationDate.isBefore(LocalDate.now())) {
	                errors.put("reservationDate", "過去の日付は予約できません。");
	            }
	        } catch (DateTimeParseException e) {
	            errors.put("reservationDate",
	                    "利用日を正しい形式で入力してください。");
	        }
	    }

	    // 開始時刻チェック
	    LocalTime startTime = null;

	    if (start == null || start.isBlank()) {
	        errors.put("startTime", "開始時刻を入力してください。");
	    } else {
	        try {
	            startTime = LocalTime.parse(start);
	        } catch (DateTimeParseException e) {
	            errors.put("startTime", "時刻を正しい形式で入力してください。");
	        }
	    }

	    // 終了時刻チェック
	    LocalTime endTime = null;

	    if (end == null || end.isBlank()) {
	        errors.put("endTime", "終了時刻を入力してください。");
	    } else {
	        try {
	            endTime = LocalTime.parse(end);
	        } catch (DateTimeParseException e) {
	            errors.put("endTime", "時刻を正しい形式で入力してください。");
	        }
	    }

	    // 時間の前後チェック
	    if (startTime != null && endTime != null) {
	        if (!startTime.isBefore(endTime)) {
	            errors.put("endTime",
	                    "終了時刻は開始時刻より後にしてください。");
	        }
	    }

	    // 本日の過去時刻チェック
	    if (reservationDate != null && startTime != null
	            && reservationDate.equals(LocalDate.now())
	            && !startTime.isAfter(LocalTime.now())) {

	        errors.put("startTime",
	                "本日の予約は、現在時刻より後の開始時刻を指定してください。");
	    }

	    // 予約人数チェック
	    if (attendees == null || attendees.isBlank()) {
	        errors.put("attendees", "予約人数を入力してください。");
	    } else {
	        try {
	            int count = Integer.parseInt(attendees);

	            if (count < 1) {
	                errors.put("attendees",
	                        "予約人数は1以上で入力してください。");
	            }
	        } catch (NumberFormatException e) {
	            errors.put("attendees",
	                    "予約人数は数値で入力してください。");
	        }
	    }

	    // 件名チェック
	    if (purpose == null || purpose.isBlank()) {
	        errors.put("purpose", "件名を入力してください。");
	    } else if (purpose.length() > 100) {
	        errors.put("purpose",
	                "件名は100文字以内で入力してください。");
	    }

	    // 備考チェック
	    if (note != null && note.length() > 400) {
	        errors.put("note",
	                "備考は400文字以内で入力してください。");
	    }

	    // 全エラーをまとめて返す
	    if (!errors.isEmpty()) {
	        throw new ValidationException(errors);
	    }
	}

	//追加：S0030 入力チェック =====
	public static Map<String, String> getValidate(String name, String mail, String password,
			String passwordConfirm, String roleStr) {

		Map<String, String> errors = new LinkedHashMap<>();

		// 1-1 未入力チェック
		if (name == null || name.isBlank()) {
			errors.put("name", "氏名を入力してください。");
		}
		// 1-2 桁数チェック（20文字超）
		// else ifは前のifがfalseのときだけ実行される → NullPointerException対策
		else if (name.length() > 20) {
			errors.put("name", "氏名は20文字以内で入力してください。");
		}

		// 1-3 未入力チェック
		if (mail == null || mail.isBlank()) {
			errors.put("mail", "メールアドレスを入力してください。");
		}
		// 1-4 形式チェック
		else if (!mail.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
			errors.put("mail", "メールアドレスを正しく入力してください。");
		}
		// 1-5 桁数チェック（100文字超）
		else if (mail.length() > 100) {
			errors.put("mail", "メールアドレスは100文字以内で入力してください。");
		}
		// ※1-6 重複チェックはServletからServiceを呼んで行う

		// 1-7 未入力チェック
		if (password == null || password.isBlank()) {
			errors.put("password", "パスワードを入力してください。");
		}
		// 1-8 桁数チェック（8～30文字）
		else if (password.length() < 8 || password.length() > 30) {
			errors.put("password", "パスワードは8〜30文字で入力してください。");
		}
		// 1-9 一致チェック
		else if (!password.equals(passwordConfirm)) {
			errors.put("passwordConfirm", "パスワードとパスワード（確認用）が一致しません。");
		}

		// 1-10 未選択チェック
		if (roleStr == null || roleStr.isBlank()) {
			errors.put("role", "ロールを選択してください。");
		}
		// 1-10 値チェック（1・2・99以外）
		else if (!roleStr.equals("1") && !roleStr.equals("2") && !roleStr.equals("99")) {
			errors.put("role", "ロールを正しく選択してください。");
		}

		return errors;
	}

	//単体テストで発生したNGの修正のための追加内容（S0020）
	public static Map<String, String> S0020error(String startDateStr, String endDateStr) {
		Map<String, String> error = new HashMap<>();

		//開始日及び終了日の前後関係を確認したいため、LocalDate型の変数を用意する！
		LocalDate startDate = null;
		LocalDate endDate = null;

		if (startDateStr != null && !startDateStr.isBlank()) {
			try {
				//日付形式のパースチェックを行いたい！
				startDate = LocalDate.parse(startDateStr);
			} catch (DateTimeParseException e) {
				error.put("startDate", "利用日を正しい形式で入力してください。");
			}
		}

		if (endDateStr != null && !endDateStr.isBlank()) {
			try {
				endDate = LocalDate.parse(endDateStr);
			} catch (DateTimeParseException e) {
				error.put("endDate", "利用日を正しい形式で入力してください。");
			}
		}

		if (startDate != null && endDate != null) {
			if (startDate.isAfter(endDate)) {
				error.put("orderDate", "利用日の範囲が正しくありません。");
			}
		}

		return error;

	}
	
	//C0010 ログイン　入力チェック
	public static Map<String, String> validateLogin(String mail, String password) {

		Map<String, String> errors = new LinkedHashMap<>();

		// 1-3 未入力チェック
		if (mail == null || mail.isBlank()) {
			errors.put("mail", "メールアドレスを入力してください。");
		}
		// 1-4 形式チェック
		else if (!mail.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
			errors.put("mail", "メールアドレスを正しく入力してください。");
		}
		// 1-5 桁数チェック（100文字超）
		else if (mail.length() > 100) {
			errors.put("mail", "メールアドレスは100文字以内で入力してください。");
		}

		// 1-7 未入力チェック
		if (password == null || password.isBlank()) {
			errors.put("password", "パスワードを入力してください。");
		}
		// 1-8 桁数チェック（8～30文字）
		else if (password.length() < 8 || password.length() > 30) {
			errors.put("password", "パスワードは8〜30文字で入力してください。");
		}

		return errors;
	}

}
