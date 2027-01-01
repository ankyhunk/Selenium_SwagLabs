package ankuragupta.swaglabs.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import ankuragupta.swaglabs.abstractcomponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent{
	
	@FindBy(id="first-name")
	WebElement firstName;
	@FindBy(id="last-name")
	WebElement lastName;
	@FindBy(id="postal-code")
	WebElement postCode;
	@FindBy(id="continue")
	WebElement continueB;
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
	}

	public void fillDetails() {
		firstName.sendKeys("ABC");
		lastName.sendKeys("XYZ");
		postCode.sendKeys("123");
	}
	
	public CheckoutOverviewPage checkOrder()
	{
		continueB.click();
		return new CheckoutOverviewPage(driver);
	}
}
