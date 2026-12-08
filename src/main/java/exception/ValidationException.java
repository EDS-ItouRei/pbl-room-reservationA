package exception;

import java.util.Collections;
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

        if (roomId == null || roomId.isBlank()) {
            errors.put("roomId", "会議室を選択してください。");
        }

        if (date == null || date.isBlank()) {
            errors.put("reservationDate", "利用日を入力してください。");
        }

        if (start == null || start.isBlank()) {
            errors.put("startTime", "開始時刻を入力してください。");
        }

        if (end == null || end.isBlank()) {
            errors.put("endTime", "終了時刻を入力してください。");
        }

        if (attendees == null || attendees.isBlank()) {
            errors.put("attendees", "利用人数を入力してください。");
        }

        if (purpose == null || purpose.isBlank()) {
            errors.put("purpose", "件名を入力してください。");
        }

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
    
}

