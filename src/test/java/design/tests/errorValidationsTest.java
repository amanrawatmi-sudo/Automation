package design.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import design.baseTestComponents.BaseTest;
import design.baseTestComponents.testRetry;
import design.pageObject.AddToCart;
import design.pageObject.CheckoutCart;
import design.pageObject.confirmationPage;
import design.pageObject.productCatalogue;

public class errorValidationsTest extends BaseTest{

	@Test(groups={"ErrorHandling"},retryAnalyzer=testRetry.class)
   public void submitOrderValidation() throws IOException, InterruptedException  // Now if i want to know this will fail once then i will add retry here
	{
		// TODO Auto-generated method stub
        landingPage.loginApplication("amanrawa00i@gmail.com", "1Amshyrawat@");
        //ng-tns-c4-4 ng-star-inserted ng-trigger ng-trigger-flyInOut ngx-toastr toast-error
        Assert.assertEquals("Incorrect email or password.",landingPage.getErrorMessage());// Removed or to fail this to get screenshot example
}
	@Test
	public void productErrorValidation() throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		productCatalogue productsCatalogue = landingPage.loginApplication("amanrawatmi@gmail.com", "1Amshyrawat@");
		List<WebElement> products = productsCatalogue.getProductList();
		productsCatalogue.addProductToCart(productName);
		AddToCart addToCart = productsCatalogue.goToCartPage();
		boolean result = addToCart.verifyCartElements("ZARA COAT 33");
		Assert.assertFalse(result);// Validation can not be added to page object classes

	}
}
