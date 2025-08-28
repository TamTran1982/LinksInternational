package web.interfaces;

public class CheckoutPageUI {		
	public static final String FIRSTNAME_TXT = "//input[@id='first-name']";
	public static final String LASTNAME_TXT = "//input[@id='last-name']";
	public static final String POST_CODE_TXT = "//input[@id='postal-code']";
	public static final String CANCEL_BUTTON = "//input[@id='cancel']";
	public static final String CONTINUE_BUTTON = "//input[@id='continue']";
	public static final String FINISH_BUTTON = "//button[@id='finish']";
	public static final String FINISH_MSG = "//h2[contains(text(), 'Thank you for your order!')]";
	public static final String OPEN_MENU = "//button[@id='react-burger-menu-btn']";
	public static final String RESET_MENU = "//div[@class='bm-menu']//a[contains(text(), 'Reset App State')]";
	public static final String ABOUT_MENU = "//div[@class='bm-menu']//a[contains(text(), 'About')]";
	public static final String LOGOUT_MENU = "//div[@class='bm-menu']//a[contains(text(), 'Logout')]";
}

