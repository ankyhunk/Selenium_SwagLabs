package ankuragupta.swaglabs.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import ankuragupta.swaglabs.abstractcomponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {
		
	@FindBy(className="shopping_cart_link")
	WebElement cartLink;
	
	public ProductCatalogue(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
	}
	
	public void addProductToCart(String product)
	{
		driver.findElement(By.xpath("//div[@class='inventory_item'][.//div[contains(@class,'inventory_item_name') and text()='"
				+ product + "']]//button")).click();
	}
	
	public CartPage goToCart() {
		cartLink.click();
		return new CartPage(driver);
	}
}
