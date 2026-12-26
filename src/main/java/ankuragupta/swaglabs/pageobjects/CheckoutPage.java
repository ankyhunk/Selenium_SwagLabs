package ankuragupta.swaglabs.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ankuragupta.swaglabs.AbstractComponents.AbstractComponent;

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
	
	public ConfirmationPage checkOrder()
	{
		continueB.click();
		return new ConfirmationPage(driver);
	}
}
