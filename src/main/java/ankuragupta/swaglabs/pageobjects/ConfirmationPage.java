package ankuragupta.swaglabs.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ankuragupta.swaglabs.AbstractComponents.AbstractComponent;

public class ConfirmationPage extends AbstractComponent{
		
	@FindBy(id="finish")
	WebElement finish;

	@FindBy(css=".cart_item .inventory_item_name")
	List<WebElement> checkProd;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
	}
	
	public Boolean verifyOrderDisplay(String product) {
		Boolean match = checkProd.stream().anyMatch(products -> products.getText().equalsIgnoreCase(product));
		return match;

	}
	
	public OrderPage submitOrder()
	{
		finish.click();
		return new OrderPage(driver);
	}

}
