package design.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import design.AbstractComponenets.AbstractComponent;

public class CheckoutCart extends AbstractComponent{
	
	WebDriver driver;
	public CheckoutCart(WebDriver driver)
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
	@FindBy(xpath="//button[contains(@class,'ta-item')][2]")
	private WebElement button1;
	@FindBy(css = "[placeholder='Select Country']")
	private WebElement country;
	@FindBy(css=".action__submit")
	private WebElement submitButton;
	
	By resultBy = By.cssSelector(".ta-results");
	
	//Action Method
	
	public void checkoutCart(String countryName)
	{
		Actions a = new Actions(driver);
	    a.sendKeys(country,countryName).build().perform();
	    waitForElementToAppear(resultBy);
	    button1.click();
	}
	
	public confirmationPage submitOrder()
	{
		  submitButton.click();
		  return new confirmationPage(driver);
	}
}
