package web.pages;

import org.openqa.selenium.WebDriver;

import commons.AbstractPage;
import web.interfaces.LoginPageUI;

public class LoginPagePO extends AbstractPage{
	WebDriver driver;
	
	public LoginPagePO(WebDriver driver_) {
		this.driver = driver_;
	}	

	public void inputUserName(String user) {
		waitForControlClickable(driver, LoginPageUI.USERNAME_TXT);
		clearToElement(driver, LoginPageUI.USERNAME_TXT);
		sendkeyToElement(driver, LoginPageUI.USERNAME_TXT, user);
	}
	public void inputPassword(String pass) {
		waitForControlClickable(driver, LoginPageUI.PASS_TXT);
		clearToElement(driver, LoginPageUI.PASS_TXT);
		sendkeyToElement(driver, LoginPageUI.PASS_TXT, pass);
	}
	public void clickToLoginButton() {
		waitForControlClickable(driver, LoginPageUI.LOGIN_BTN);
		clickToElement(driver, LoginPageUI.LOGIN_BTN);
	}
	public boolean checkExistErrMessage() {
		waitForControlClickable(driver, LoginPageUI.ERR_MSG);
		return isControlDisplayed(driver, LoginPageUI.ERR_MSG);
	}
	public InventoryPagePO clickToLoginSuccButton() {
		waitForControlClickable(driver, LoginPageUI.LOGIN_BTN);
		clickToElement(driver, LoginPageUI.LOGIN_BTN);
		return PageFactoryManager.getInventoryPage(driver);
	}
	 
}
