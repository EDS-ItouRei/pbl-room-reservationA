package model;

public class Account {
	//属性
	private int accountId;
	private String name;
	private String mail;
	private String password;
	private int role;

	//コンストラクタ
	public Account(int accountId, String name, String mail, String password, int role) {
		this.accountId = accountId;
		this.name = name;
		this.mail = mail;
		this.password = password;
		this.role = role;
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

	public int getRole() {
		return role;
	}
	
	

}
