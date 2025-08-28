package web.testscript;

import commons.AbstractTest;
import web.pages.LoginPagePO;
import web.pages.ResetPagePO;
import web.pages.CartPagePO;
import web.pages.CheckoutPagePO;
import web.pages.InventoryPagePO;
import web.pages.PageFactoryManager;
import web.pages.ProductDetailsPagePO;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestScriptForWeb extends AbstractTest {
	private WebDriver driver;	
	private LoginPagePO loginPage;
	private InventoryPagePO inventoryPage;
	private ProductDetailsPagePO productdetailsPage;
	private CartPagePO cartPage;
	private CheckoutPagePO checkoutPage;
	
	@Parameters({ "browser", "url", "version" })
	@BeforeClass
	public void beforeClass(String browser, String url, String version) {
		driver = openMultiBrowser(browser, url, version);
		loginPage = PageFactoryManager.getLoginPage(driver);

	}

	@Test
	public void TC_01_CheckWhenLoginFail() throws Exception {
		loginPage.inputUserName("test1");
		loginPage.inputPassword("test1");
		loginPage.clickToLoginButton();
		loginPage.checkExistErrMessage();
		loginPage.sleepInSeconds(1);
	}

	@Test
	public void TC_02_CheckWhenLoginSucc() throws Exception {
		loginPage.inputUserName("standard_user");
		loginPage.inputPassword("secret_sauce");
		inventoryPage = loginPage.clickToLoginSuccButton();
		inventoryPage.sleepInSeconds(1);
	}
	
	@Test
	public void TC_03_CheckProductsListExist() throws Exception {
		inventoryPage.checkItemsListExist();
		inventoryPage.sleepInSeconds(1);
	}

	/*
	 * @Test public void TC_04_CheckProductDetailsExist() throws Exception {
	 * inventoryPage.checkItemDetailsExist(); inventoryPage.sleepInSeconds(1); }
	 */
	
	@Test
	public void TC_05_CheckViewProductDetails() throws Exception {
		productdetailsPage=inventoryPage.clickToItem();
		productdetailsPage.sleepInSeconds(1);
		inventoryPage=productdetailsPage.clickToBackButton();
		inventoryPage.sleepInSeconds(1);
	}
	
	@Test
	public void TC_06_CheckAddMultipleItemsToCart() throws Exception {
		cartPage=inventoryPage.clickAddMultiplesItemsToCart();		
		cartPage.sleepInSeconds(1);
	}
	
	@Test
	public void TC_07_CheckCartBadgeUpdate() throws Exception {
		cartPage.checkCartBadgeUpdate();
		cartPage.sleepInSeconds(1);
	}
	
	@Test
	public void TC_08_CheckRemoveInCartBadge() throws Exception {
		cartPage.checkRemoveItemInCart();		
		cartPage.sleepInSeconds(1);
	}
	
	@Test
	public void TC_09_CheckInputInfoAtCheckout() throws Exception {
		checkoutPage=cartPage.clickToCheckoutButton();
		checkoutPage.checkOutNavigateStepOne();
		checkoutPage.inputToFirstname("Tam");
		checkoutPage.inputToLastname("Tran");
		checkoutPage.inputToPostCode("+084");
		checkoutPage.clickToContinueButton();
		checkoutPage.checkOutNavigateStepTwo();
		checkoutPage.takeSnapShot(driver, "MyScreenShot/screenshot.png");
		
		checkoutPage.clickToFinishButton();
		checkoutPage.checkOutNavigateStepComplete();
		verifyTrue(checkoutPage.checkFinishMsg());		
		checkoutPage.sleepInSeconds(1);
	}
	
	@Test
	public void TC_10_CheckLogoutButton() throws Exception {
		loginPage=checkoutPage.clickToLogout();				
		loginPage.sleepInSeconds(1);
	}
	
	
	
	@Parameters({ "browser" })
	@AfterClass
	public void afterClass(String browser) {
		closeBrowser(browser);
	}

}
