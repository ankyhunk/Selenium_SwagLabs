package ankuragupta.swaglabs.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ankuragupta.swaglabs.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{
	@FindBy(css=".cart_item .inventory_item_name")
	List<WebElement> cartProd;
	
	@FindBy(id="checkout")
	WebElement checkOut;
	
	public CartPage (WebDriver driver) {
		super(driver);
	}
	
	public Boolean verifyProductDisplay(String product) {
		Boolean match = cartProd.stream().anyMatch(products -> products.getText().equalsIgnoreCase(product));
		return match;
	}

	public boolean isEmpty() {
		// the Checkout button shows the cart page has loaded, so there is no need to wait for items
		checkOut.isDisplayed();
		Duration implicitWait = driver.manage().timeouts().getImplicitWaitTimeout();
		driver.manage().timeouts().implicitlyWait(Duration.ZERO);
		try {
			return cartProd.isEmpty();
		} finally {
			driver.manage().timeouts().implicitlyWait(implicitWait);
		}
	}

	public CheckoutPage goToCheckout() {
		checkOut.click();
		return new CheckoutPage(driver);
	}
}
