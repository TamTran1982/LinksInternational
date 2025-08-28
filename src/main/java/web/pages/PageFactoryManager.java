package web.pages;

import org.openqa.selenium.WebDriver;

public class PageFactoryManager {

	private static InventoryPagePO inventoryPage;
	private static LoginPagePO loginPage;
	private static ProductDetailsPagePO productdetailsPage;
	private static CartPagePO cartPage;
	private static CheckoutPagePO checkoutPage;
	private static ResetPagePO resetPage;
	
	public static ResetPagePO getResetApp(WebDriver driver_) {
		if (resetPage == null) {
			return new ResetPagePO(driver_);
		}
		return resetPage;
	}
	
	public static CheckoutPagePO getCheckoutPage(WebDriver driver_) {
		if (checkoutPage == null) {
			return new CheckoutPagePO(driver_);
		}
		return checkoutPage;
	}
	
	public static InventoryPagePO getInventoryPage(WebDriver driver_) {
		if (inventoryPage == null) {
			return new InventoryPagePO(driver_);
		}
		return inventoryPage;
	}

	public static LoginPagePO getLoginPage(WebDriver driver_) {
		if (loginPage == null) {
			return new LoginPagePO(driver_);
		}
		return loginPage;
	}
	
	public static ProductDetailsPagePO getProductDetailsPage(WebDriver driver_) {
		if (productdetailsPage == null) {
			return new ProductDetailsPagePO(driver_);
		}
		return productdetailsPage;
	}
	
	public static CartPagePO getCartPage(WebDriver driver_) {
		if (cartPage == null) {
			return new CartPagePO(driver_);
		}
		return cartPage;
	}
	
}
