package ankuragupta.swaglabs.tests;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import ankuragupta.swaglabs.data.DataReader;
import ankuragupta.swaglabs.pageobjects.CartPage;
import ankuragupta.swaglabs.pageobjects.CheckoutOverviewPage;
import ankuragupta.swaglabs.pageobjects.CheckoutPage;
import ankuragupta.swaglabs.pageobjects.ConfirmationPage;
import ankuragupta.swaglabs.pageobjects.ProductCatalogue;
import ankuragupta.swaglabs.testcomponents.BaseTest;

public class SubmitOrderTest extends BaseTest{
	@Test(dataProvider="getData",dataProviderClass=DataReader.class,groups= {"Purchase"})
	public void submitOrder(List<String> productNames) throws IOException, InterruptedException
	{
		ConfirmationPage confirmationPage = placeOrder(productNames);
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertEquals(confirmMessage,"Thank you for your order!");
	}
	private ConfirmationPage placeOrder(List<String> productNames)
	{
		ProductCatalogue productCatalogue = landingPage.loginApplication(dotenv.get("SAUCE_USERNAME"), dotenv.get("SAUCE_PASSWORD"));
		for (String product : productNames) {
			productCatalogue.addProductToCart(product);
		}
		CartPage cartPage = productCatalogue.goToCart();
		for (String product : productNames) {
			Boolean cartMatch = cartPage.verifyProductDisplay(product);
			Assert.assertTrue(cartMatch,product+" not in cart");
		}
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.fillDetails();
		CheckoutOverviewPage overviewPage=checkoutPage.checkOrder();
		for (String product : productNames) {
			Boolean checkMatch = overviewPage.verifyOrderDisplay(product);
			Assert.assertTrue(checkMatch,product+" not in order");
		}
		return overviewPage.submitOrder();
	}
	@Test(dataProvider="getData",dataProviderClass=DataReader.class,dependsOnMethods= {"submitOrder"},groups= {"Purchase"})
	public void cartIsEmptyAfterOrder(List<String> productNames) {
		placeOrder(productNames).getConfirmationMessage();
		CartPage cartPage = new ProductCatalogue(driver).goToCart();
		Assert.assertTrue(cartPage.isEmpty(),"Cart is not empty after order");
	}
	
}
