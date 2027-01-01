package ankuragupta.swaglabs.tests;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import ankuragupta.swaglabs.data.DataReader;
import ankuragupta.swaglabs.pageobjects.CartPage;
import ankuragupta.swaglabs.pageobjects.ProductCatalogue;
import ankuragupta.swaglabs.testcomponents.BaseTest;
import ankuragupta.swaglabs.testcomponents.Retry;

public class ErrorValidationsTest extends BaseTest{
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException{
		landingPage.loginApplication("locked_out_user", dotenv.get("SAUCE_PASSWORD"));
		Assert.assertEquals(landingPage.getErrorMessage(), "Epic sadface: Sorry, this user has been locked out.");
	}
	@Test(dataProvider="getData",dataProviderClass=DataReader.class,groups= {"ErrorHandling"})
	public void ProductErrorValidation(List<String> productNames) throws IOException, InterruptedException{
		ProductCatalogue productCatalogue = landingPage.loginApplication(dotenv.get("SAUCE_USERNAME"), dotenv.get("SAUCE_PASSWORD"));
		for (String product : productNames) {
			productCatalogue.addProductToCart(product);
		}
		CartPage cartPage = productCatalogue.goToCart();
		for (String product : productNames) {
			Assert.assertTrue(cartPage.verifyProductDisplay(product),product+" not in cart");
		}
		Boolean cartMatch = cartPage.verifyProductDisplay("Abcdef");
		Assert.assertFalse(cartMatch,"Abcdef should not be in cart");
	}
	
}
