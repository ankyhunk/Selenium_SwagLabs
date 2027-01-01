package ankuragupta.swaglabs.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import ankuragupta.swaglabs.abstractcomponents.AbstractComponent;

public class ConfirmationPage extends AbstractComponent {
		
	@FindBy(css="h2.complete-header")
	WebElement confirmMsg;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
	}
	
	public String getConfirmationMessage()
	{
		return confirmMsg.getText();
	}

}
