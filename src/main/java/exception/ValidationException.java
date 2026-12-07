package exception;

import java.util.ArrayList;
import java.util.List;

import service.AccountService;

public class ValidationException {

	//エラーをリストに加えて、管理していきたい
	public List<String> getValidate(String name, String mail, String password, String passwordConfirm, String roleStr) {

		List<String> errorList = new ArrayList<>();

		// 1-1 氏名 未入力チェック
		if (name == null || name.isBlank()) {
			String error1 = "氏名を入力してください。";
			errorList.add(error1);
		}

		// 1-2 氏名 桁数チェック（20文字超）
		if (name.length() > 20) {
			String error2 = "氏名は20文字以内で入力してください。";
			errorList.add(error2);
		}
		
		// 1-3 メールアドレス 未入力チェック
		if (mail == null || mail.isBlank()) {
			String error3 = "メールアドレスを入力してください。";
			errorList.add(error3);
		}
		
		// 1-4 メールアドレス 形式チェック
		if (!mail.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
			String error4 = "メールアドレスを正しく入力してください。";
			errorList.add(error4);	
		}
		
		// 1-5 メールアドレス 桁数チェック（100文字超）
		if (mail.length() > 100) {
			String error5 = "メールアドレスは100文字以内で入力してください。";
			errorList.add(error5);
		}
		
		// ★1-6 メールアドレス 重複チェック（DBに問い合わせる）
		AccountService service = new AccountService(dataSource);
		if (service.isMailDuplicate(mail)) {
				errorList.add("このメールアドレスは既に登録されています。");
				}

		return errorList;

	}

}
