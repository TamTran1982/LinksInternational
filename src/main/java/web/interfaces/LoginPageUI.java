package web.interfaces;

public class LoginPageUI {
	public static final String USERNAME_TXT = "//form//input[@id='user-name']";
	public static final String PASS_TXT = "//form//input[@id='password']";
	public static final String LOGIN_BTN = "//form//input[@id='login-button']";
	
	public static final String ERR_MSG = "//h3[contains(text(), 'Epic sadface: Username and password do not match any user in this service')]";
	
}

