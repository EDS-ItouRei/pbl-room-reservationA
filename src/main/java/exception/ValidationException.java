package exception;

import java.util.ArrayList;
import java.util.List;

public class ValidationException {

	//S0030: エラーをリストに加えて、管理していきたい
	public List<String> getValidate(String name, String mail, String password, String passwordConfirm, String roleStr) {

		List<String> errorList = new ArrayList<>();

		// 1-1 氏名 未入力チェック
		if (name == null || name.isBlank()) {
			String error1 = "氏名を入力してください。";
			errorList.add(error1);
		}

		// 1-2 氏名 桁数チェック（20文字超）
		// else ifは、前のifの条件がfalseだったときだけ実行されるので、
		// NullPointerException対策
		else if (name.length() > 20) {
			String error2 = "氏名は20文字以内で入力してください。";
			errorList.add(error2);
		}

		// 1-3 メールアドレス 未入力チェック
		if (mail == null || mail.isBlank()) {
			String error3 = "メールアドレスを入力してください。";
			errorList.add(error3);
		}

		// 1-4 メールアドレス 形式チェック
		else if (!mail.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
			String error4 = "メールアドレスを正しく入力してください。";
			errorList.add(error4);
		}

		// 1-5 メールアドレス 桁数チェック（100文字超）
		else if (mail.length() > 100) {
			String error5 = "メールアドレスは100文字以内で入力してください。";
			errorList.add(error5);
		}
		
		// ※重複チェックはServletからServiceを呼んで行う

		// 1-7 パスワード 未入力チェック
		if (password == null || password.isBlank()) {
			String error6 = "パスワードを入力してください。";
			errorList.add(error6);
		}

		// 1-8 パスワード 桁数チェック（8～30文字）
		else if (password.length() < 8 || password.length() > 30) {
			String error7 = "パスワードは8〜30文字で入力してください。";
			errorList.add(error7);
		}

		// 1-9 パスワード一致チェック
		else if (!password.equals(passwordConfirm)) {
			String error8 = "パスワードとパスワード（確認用）が一致しません。";
			errorList.add(error8);
		}

		// 1-10 ロール 未選択チェック
		if (roleStr == null || roleStr.isBlank()) {
			String error9 = "ロールを選択してください。";
			errorList.add(error9);
		}

		// 1-10 ロール 値チェック（1・2・99以外）
		else if (!roleStr.equals("1") && !roleStr.equals("2") && !roleStr.equals("99")) {
			String error10 = "ロールを正しく選択してください。";
			errorList.add(error10);
		}

		return errorList;

	}

}
