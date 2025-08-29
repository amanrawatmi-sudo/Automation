package design.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import design.baseTestComponents.BaseTest;
import design.pageObject.AddToCart;
import design.pageObject.CheckoutCart;
import design.pageObject.OrderPage;
import design.pageObject.confirmationPage;
import design.pageObject.productCatalogue;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";
	@Test(dataProvider="getData", groups={"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		productCatalogue productsCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productsCatalogue.getProductList();
		productsCatalogue.addProductToCart(input.get("product"));
		AddToCart addToCart = productsCatalogue.goToCartPage();
		boolean result = addToCart.verifyCartElements(input.get("product"));
		Assert.assertTrue(result);// Validation can not be added to page object classes , it is only used to
									// perform actions

		CheckoutCart checkOutCart = addToCart.checkout();
		checkOutCart.checkoutCart("INDIA");
		confirmationPage confirmPage = checkOutCart.submitOrder();
		String conMessage = confirmPage.confirmationMessage();
		Assert.assertTrue(conMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
	
	//To verify the Zara 3 is displaying in the order page
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest()
	{
		productCatalogue productsCatalogue = landingPage.loginApplication("amanrawatmi@gmail.com", "1Amshyrawat@");
		OrderPage orderPage = productsCatalogue.goToOrdersPage();
		Assert.assertTrue(orderPage.verifyOrderElements(productName));
	}
	
	// Driving out the data from Json
	
	@DataProvider
	public Object[][] getData() throws IOException
	{ // Using Object as our key value pair can be of any data type
		//HashMap<Object,Object> map = new HashMap<Object,Object>();
		
		
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email", "amanrawatmi@gmail.com");
//		map.put("password", "1Amshyrawat@");
//		map.put("product", "ZARA COAT 3");
//		
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("email", "amshyrawat12@gmail.com");
//		map1.put("password", "1Amshyrawat@");
//		map1.put("product", "ADIDAS ORIGINAL");
		List<HashMap<String,String>> data =  getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//design//data//purchaseOrder.json");
		//return new Object[][] {{"amanrawatmi@gmail.com", "1Amshyrawat@", "ZARA COAT 3"},{"amshyrawat12@gmail.com", "1Amshyrawat@","ADIDAS ORIGINAL"}};
		//return new Object[][] {{map},{map1}};
		return new Object[][] {{data.get(0)},{data.get(1)}};

}
}
