package web.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.testng.Assert;
import commons.AbstractPage;
import web.interfaces.InventoryPageUI;


public class InventoryPagePO extends AbstractPage {
	WebDriver driver;

	public InventoryPagePO(WebDriver driver_) {
		this.driver = driver_;
	}

	public void checkItemsListExist() {
		List<WebElement> products = driver.findElements(By.xpath(InventoryPageUI.ITEMS_LIST));
		Assert.assertTrue(products.size() > 0, "Products displayed on Inventory Page!");
		System.out.println("Total products listed: " + products.size());
		Assert.assertEquals(products.size(), 6, "Number of products is match expected!");
	}

	public void checkItemDetailsExist() {
		List<WebElement> products = driver.findElements(By.xpath(InventoryPageUI.ITEMS_LIST));
		Assert.assertTrue(products.size() > 0, "No products found!");

		for (int i = 1; i <= products.size(); i++) {

			String nameXpath = "(" + InventoryPageUI.ITEMS_LIST + ")[" + i + "]" + InventoryPageUI.ITEM_NAME;
			String priceXpath = "(" + InventoryPageUI.ITEMS_LIST + ")[" + i + "]" + InventoryPageUI.ITEM_PRICE;
			String imgXpath = "(" + InventoryPageUI.ITEMS_LIST + ")[" + i + "]" + InventoryPageUI.ITEM_IMG;

			WebElement nameEl = driver.findElement(By.xpath(nameXpath));
			WebElement priceEl = driver.findElement(By.xpath(priceXpath));
			WebElement imgEl = driver.findElement(By.xpath(imgXpath));

			Assert.assertTrue(nameEl.isDisplayed(), "Product name not visible at index " + i);
			Assert.assertTrue(priceEl.isDisplayed(), "Product price not visible at index " + i);
			Assert.assertTrue(imgEl.isDisplayed(), "Product image not visible at index " + i);

			System.out.println("Product " + i + ": " + nameEl.getText() + " | " + priceEl.getText() + " | Img: "
					+ imgEl.getAttribute("src"));
		}
	}

	public ProductDetailsPagePO clickToItem() {
		waitForControlClickable(driver, InventoryPageUI.ITEM_DETAILS);
		clickToElementByJS(driver, InventoryPageUI.ITEM_DETAILS);
		return PageFactoryManager.getProductDetailsPage(driver);
	}
	
	public CartPagePO clickAddMultiplesItemsToCart() {
		waitForControlClickable(driver, InventoryPageUI.ADD_TO_CART_ITEM_1);
		clickToElement(driver, InventoryPageUI.ADD_TO_CART_ITEM_1);
		waitForControlClickable(driver, InventoryPageUI.ADD_TO_CART_ITEM_2);
		clickToElement(driver, InventoryPageUI.ADD_TO_CART_ITEM_2);
		waitForControlClickable(driver, InventoryPageUI.ADD_TO_CART_ITEM_3);
		clickToElement(driver, InventoryPageUI.ADD_TO_CART_ITEM_3);
		waitForControlClickable(driver, InventoryPageUI.CART_ICON);
		clickToElement(driver, InventoryPageUI.CART_ICON);
		return PageFactoryManager.getCartPage(driver);
	}
	
	
	
}
