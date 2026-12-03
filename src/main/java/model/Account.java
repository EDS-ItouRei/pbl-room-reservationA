package model;

public class Account {
	//属性
	private int accountId;
	private String name;
	private String mail;
	private String password;

	//コンストラクタ
	public Account(int accountId, String name, String mail, String password) {
		this.accountId = accountId;
		this.name = name;
		this.mail = mail;
		this.password = password;
	}

	//getter
	public int getAccountId() {
		return accountId;
	}

	public String getName() {
		return name;
	}

	public String getMail() {
		return mail;
	}

	public String getPassword() {
		return password;
	}

}
