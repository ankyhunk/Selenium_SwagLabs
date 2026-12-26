package ankuragupta.swaglabs.tests;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import TestComponents.BaseTest;
import TestComponents.Retry;
import ankuragupta.swaglabs.data.PurchaseOrder;
import ankuragupta.swaglabs.pageobjects.CartPage;
import ankuragupta.swaglabs.pageobjects.ProductCatalogue;

@Listeners(TestComponents.Listeners.class)
public class ErrorValidationsTest extends BaseTest{
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException{
		landingPage.loginApplication("locked_out_user", "secret_sauce");
		Assert.assertEquals(landingPage.getErrorMessage(), "Epic sadface: Sorry, this user has been locked out.");
	}
	@Test(dataProvider="getData",dataProviderClass=SubmitOrderTest.class)
	public void ProductErrorValidation(PurchaseOrder order) throws IOException, InterruptedException{
		List<String> productNames = order.getProductName();
		ProductCatalogue productCatalogue = landingPage.loginApplication(dotenv.get("SAUCE_USERNAME"), dotenv.get("SAUCE_PASSWORD"));
		for (String product : productNames) {
			productCatalogue.addProductToCart(productCatalogue.getProductList(), product);
		}
		CartPage cartPage = productCatalogue.goToCart();
		for (String product : productNames) {
			Assert.assertTrue(cartPage.verifyProductDisplay(product),product+" not in cart");
		}
		Boolean cartMatch = cartPage.verifyProductDisplay("Abcdef");
		Assert.assertFalse(cartMatch,"Abcdef should not be in cart");
	}
}
