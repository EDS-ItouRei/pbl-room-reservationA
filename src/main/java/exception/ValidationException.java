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
}

