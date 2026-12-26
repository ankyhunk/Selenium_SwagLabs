package ankuragupta.swaglabs.tests;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import TestComponents.BaseTest;
import ankuragupta.swaglabs.data.DataReader;
import ankuragupta.swaglabs.pageobjects.CartPage;
import ankuragupta.swaglabs.pageobjects.CheckoutPage;
import ankuragupta.swaglabs.pageobjects.ConfirmationPage;
import ankuragupta.swaglabs.pageobjects.OrderPage;
import ankuragupta.swaglabs.pageobjects.ProductCatalogue;

@Listeners(TestComponents.Listeners.class)
public class SubmitOrderTest extends BaseTest{
	@Test(dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(List<String> productNames) throws IOException, InterruptedException
	{
		OrderPage orderPage = placeOrder(productNames);
		String confirmMessage = orderPage.getConfirmationMessage();
		Assert.assertEquals(confirmMessage,"Thank you for your order!");
	}
	private OrderPage placeOrder(List<String> productNames)
	{
		ProductCatalogue productCatalogue = landingPage.loginApplication(dotenv.get("SAUCE_USERNAME"), dotenv.get("SAUCE_PASSWORD"));
		for (String product : productNames) {
			productCatalogue.addProductToCart(productCatalogue.getProductList(), product);
		}
		CartPage cartPage = productCatalogue.goToCart();
		for (String product : productNames) {
			Boolean cartMatch = cartPage.verifyProductDisplay(product);
			Assert.assertTrue(cartMatch,product+" not in cart");
		}
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.fillDetails();
		ConfirmationPage confirmationPage=checkoutPage.checkOrder();
		for (String product : productNames) {
			Boolean checkMatch = confirmationPage.verifyOrderDisplay(product);
			Assert.assertTrue(checkMatch,product+" not in order");
		}
		return confirmationPage.submitOrder();
	}
	@Test(dataProvider="getData",dependsOnMethods= {"submitOrder"},groups= {"Purchase"})
	public void cartIsEmptyAfterOrder(List<String> productNames) {
		placeOrder(productNames).getConfirmationMessage();
		CartPage cartPage = new ProductCatalogue(driver).goToCart();
		Assert.assertTrue(cartPage.isEmpty(),"Cart is not empty after order");
	}
	@DataProvider
	public Object[][] getData() throws IOException
	{
		return DataReader.getProducts().stream()
				.map(products -> new Object[] { List.of(products.split(",")) })
				.toArray(Object[][]::new);
	}
}
