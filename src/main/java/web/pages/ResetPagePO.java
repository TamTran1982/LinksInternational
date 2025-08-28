package web.pages;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import commons.AbstractPage;
import web.interfaces.CartPageUI;


public class ResetPagePO extends AbstractPage {
	WebDriver driver;
	int n=0;
	
	public ResetPagePO(WebDriver driver_) {
		this.driver = driver_;
	}	
	
	public int getQuantityItemsInCart() {
		waitForControlClickable(driver, CartPageUI.CART_BADGE);		
		return n=Integer.parseInt(getTextElement(driver, CartPageUI.CART_BADGE));		
	}
	
	public void checkCartBadgeUpdate() {
		Assert.assertEquals(getQuantityItemsInCart(), 3, "Cart badge is updated!");
		Assert.assertTrue(isControlDisplayed(driver, CartPageUI.CART_ITEM_NAME));
		System.out.println("Name list: "+ getTextElement(driver, CartPageUI.CART_ITEM_NAME));
	}
	
	public void checkRemoveItemInCart() {
		waitForControlClickable(driver, CartPageUI.REMOVE_BUTTON);
		clickToElementByJS(driver, CartPageUI.REMOVE_BUTTON);
		getQuantityItemsInCart();
		System.out.println("Quantity after remove: " + getQuantityItemsInCart());
	}
	
	public CheckoutPagePO clickToCheckoutButton() {
		waitForControlClickable(driver, CartPageUI.CHECKOUT_BUTTON);
		clickToElementByJS(driver, CartPageUI.CHECKOUT_BUTTON);
		return PageFactoryManager.getCheckoutPage(driver);
	}
	
}
