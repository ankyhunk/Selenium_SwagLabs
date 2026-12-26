package ankuragupta.swaglabs.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ankuragupta.swaglabs.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {
		
	@FindBy(className="inventory_item")
	List<WebElement> products;

	@FindBy(className="shopping_cart_link")
	WebElement cartLink;
	
	By productName = By.cssSelector(".inventory_item_name ");
	By addToCart = By.xpath(".//button[text()='Add to cart']");

		
	public ProductCatalogue(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
	}
	
	public List<WebElement> getProductList() {
		return products;
	}
	
	public void addProductToCart(List<WebElement> productList, String product)
	{
		WebElement addProduct =	productList.stream().filter(products->
		products.findElement(productName).getText().equals(product)).findFirst()
				.orElseThrow(() -> new IllegalArgumentException("Product not found: " + product));
		addProduct.findElement(addToCart).click();
	}	
	
	public CartPage goToCart() {
		cartLink.click();
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.urlContains("cart.html"));
		return new CartPage(driver);
	}
}
