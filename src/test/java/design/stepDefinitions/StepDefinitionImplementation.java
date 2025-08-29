package design.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import design.baseTestComponents.BaseTest;
import design.pageObject.AddToCart;
import design.pageObject.CheckoutCart;
import design.pageObject.LandingPage;
import design.pageObject.confirmationPage;
import design.pageObject.productCatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImplementation extends BaseTest{

	public LandingPage landingPage ;
	public productCatalogue productsCatalogue;
	public CheckoutCart checkOutCart;
	public confirmationPage confirmPage;
	
	@Given("I landed on ecommerce page")
	public void I_landed_on_ecommerce_page() throws IOException
	{
		landingPage=launchApplication();
}
	@Given("^Logged in with username (.+)and password (.+)$")   //using regular expressions in place of user and password to accept anything that will be sent from feature file
	public void Logged_in_with_username_and_password(String Username, String Password)
	{
		productsCatalogue = landingPage.loginApplication(Username, Password);
	}
	
	@When("^I add prdocut (.+)in cart$")
	public void I_add_product_in_cart(String productName)
	{
		List<WebElement> products = productsCatalogue.getProductList();
		productsCatalogue.addProductToCart(productName);
	}
	
	@When("^Checkout (.+) and submit the order$") // We can use And as well as When as And is conjuected to When
	public void Checkout_and_Sumbit_the_order(String productName)
	{
		AddToCart addToCart = productsCatalogue.goToCartPage();
		boolean result = addToCart.verifyCartElements(productName);
		Assert.assertTrue(result);// Validation can not be added to page object classes , it is only used to
									// perform actions

		checkOutCart = addToCart.checkout();
		checkOutCart.checkoutCart("INDIA");
		confirmPage = checkOutCart.submitOrder();
		
	}
	
	@Then("Verify {string} is displayed on confirmation page")
	public void Message_displayed_Confirmation_Page(String string)
	{
		String conMessage = confirmPage.confirmationMessage();
		Assert.assertTrue(conMessage.equalsIgnoreCase(string));
		driver.close();
	}
	
	@Then("{string} message is displayed")
	public void Error_Message_Is_Displayed(String string)
	{
		Assert.assertEquals(string,landingPage.getErrorMessage());
		driver.close();
	}
}
