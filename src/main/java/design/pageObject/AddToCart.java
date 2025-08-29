package design.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import design.AbstractComponenets.AbstractComponent;

public class AddToCart extends AbstractComponent{
	
	WebDriver driver;
	public AddToCart(WebDriver driver)
	{
		//Initialization code
		// To pass driver to parent class use SUPER
		super(driver);
		this.driver = driver;
		// Now to initialize all elements 
		PageFactory.initElements(driver, this);
	}
	
	//Page Factory
	// Construction of this element begins when we call this method:- initElements
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cart;
	
	@FindBy(css=".totalRow button")
	WebElement button;
	
	//Action Method
	
	public Boolean verifyCartElements(String productName)
	{
	    Boolean result = cart.stream().anyMatch(s->s.getText().equalsIgnoreCase(productName));
	    return result;
	}
	
	public CheckoutCart checkout()
	{
		button.click();
		CheckoutCart checkOutCart = new CheckoutCart(driver);
		return checkOutCart;
	}
}
