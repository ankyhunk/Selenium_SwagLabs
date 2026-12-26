package ankuragupta.swaglabs.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ankuragupta.swaglabs.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;
	
	@FindBy(id="user-name")
	WebElement userName;
	
	@FindBy(id="password")
	WebElement userPass;
	
	@FindBy(id="login-button")
	WebElement login;
	
	@FindBy(css="h3[data-test='error']")
	WebElement errorMessage;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public ProductCatalogue loginApplication(String email,String password)
	{
		userName.sendKeys(email);
		userPass.sendKeys(password);
		login.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;		
	}
	
	public String getErrorMessage() {
		return errorMessage.getText();
	}
	
	public void goTo(String url)
	{
		driver.get(url);
	}

}
