package web.pages;

import org.openqa.selenium.WebDriver;

import commons.AbstractPage;
import web.interfaces.ProductDetailsPageUI;

public class ProductDetailsPagePO extends AbstractPage {
	WebDriver driver;

	public ProductDetailsPagePO(WebDriver driver_) {
		this.driver = driver_;
	}

	public InventoryPagePO clickToBackButton() {
		waitForControlClickable(driver, ProductDetailsPageUI.BACK_TO_ITEMS_LIST);
		clickToElementByJS(driver, ProductDetailsPageUI.BACK_TO_ITEMS_LIST);
		return PageFactoryManager.getInventoryPage(driver);
	}

}
