package ankuragupta.swaglabs.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ankuragupta.swaglabs.AbstractComponents.AbstractComponent;

public class OrderPage extends AbstractComponent {
		
	@FindBy(css="h2.complete-header")
	WebElement confirmMsg;

	public OrderPage(WebDriver driver) {
		super(driver);
	}
	
	public String getConfirmationMessage()
	{
		return confirmMsg.getText();
	}

}
