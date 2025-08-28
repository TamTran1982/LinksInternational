package web.pages;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import commons.AbstractPage;
import web.interfaces.CheckoutPageUI;

public class CheckoutPagePO extends AbstractPage {
	WebDriver driver;
	int n = 0;

	public CheckoutPagePO(WebDriver driver_) {
		this.driver = driver_;
	}

	public void inputToFirstname(String firstname) {
		waitForControlClickable(driver, CheckoutPageUI.FIRSTNAME_TXT);
		sendkeyToElement(driver, CheckoutPageUI.FIRSTNAME_TXT, firstname);
	}

	public void inputToLastname(String lastname) {
		waitForControlClickable(driver, CheckoutPageUI.LASTNAME_TXT);
		sendkeyToElement(driver, CheckoutPageUI.LASTNAME_TXT, lastname);
	}

	public void inputToPostCode(String postcode) {
		waitForControlClickable(driver, CheckoutPageUI.POST_CODE_TXT);
		sendkeyToElement(driver, CheckoutPageUI.POST_CODE_TXT, postcode);
	}

	public void clickToContinueButton() {
		waitForControlClickable(driver, CheckoutPageUI.CONTINUE_BUTTON);
		clickToElementByJS(driver, CheckoutPageUI.CONTINUE_BUTTON);
	}

	public void clickToFinishButton() {
		waitForControlClickable(driver, CheckoutPageUI.FINISH_BUTTON);
		clickToElementByJS(driver, CheckoutPageUI.FINISH_BUTTON);
	}

	public boolean checkFinishMsg() {
		waitForControlClickable(driver, CheckoutPageUI.FINISH_MSG);
		return isControlDisplayed(driver, CheckoutPageUI.FINISH_MSG);
	}

	public void checkOutNavigateStepOne() {
		Assert.assertTrue(getCurrentURL(driver).contains("checkout-step-one.html"));
	}

	public void checkOutNavigateStepTwo() {
		Assert.assertTrue(getCurrentURL(driver).contains("checkout-step-two.html"));
	}

	public void checkOutNavigateStepComplete() {
		Assert.assertTrue(getCurrentURL(driver).contains("checkout-complete.html"));
	}
	
	public void clickToResetApp() {
		waitForControlClickable(driver, CheckoutPageUI.OPEN_MENU);
		clickToElementByJS(driver, CheckoutPageUI.OPEN_MENU);
		waitForControlClickable(driver, CheckoutPageUI.RESET_MENU);
		clickToElementByJS(driver, CheckoutPageUI.RESET_MENU);		
	}
	
	public LoginPagePO clickToLogout() {
		waitForControlClickable(driver, CheckoutPageUI.OPEN_MENU);
		clickToElementByJS(driver, CheckoutPageUI.OPEN_MENU);
		waitForControlClickable(driver, CheckoutPageUI.LOGOUT_MENU);
		clickToElementByJS(driver, CheckoutPageUI.LOGOUT_MENU);
		return PageFactoryManager.getLoginPage(driver);		
	}
	
	public void takeSnapShot(WebDriver webdriver, String fileWithPath) throws Exception{	
		TakesScreenshot scrShot =((TakesScreenshot)webdriver);	
		File SrcFile=scrShot.getScreenshotAs(OutputType.FILE);	
		File DestFile=new File(fileWithPath);		
		FileUtils.copyFile(SrcFile, DestFile);
	}
	
	
}
