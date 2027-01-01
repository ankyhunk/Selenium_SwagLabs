package ankuragupta.swaglabs.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import ankuragupta.swaglabs.abstractcomponents.AbstractComponent;

public class CheckoutOverviewPage extends AbstractComponent{
		
	@FindBy(id="finish")
	WebElement finish;

	@FindBy(css=".cart_item .inventory_item_name")
	List<WebElement> checkProd;

	public CheckoutOverviewPage(WebDriver driver) {
		super(driver);
	}
	
	public Boolean verifyOrderDisplay(String product) {
		Boolean match = checkProd.stream().anyMatch(products -> products.getText().equalsIgnoreCase(product));
		return match;

	}
	
	public ConfirmationPage submitOrder()
	{
		finish.click();
		return new ConfirmationPage(driver);
	}

}
