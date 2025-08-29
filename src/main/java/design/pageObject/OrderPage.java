package design.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import design.AbstractComponenets.AbstractComponent;

public class OrderPage extends AbstractComponent{
	
	WebDriver driver;
	public OrderPage(WebDriver driver)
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
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> productNames;
	
	
	//Action Method
	
	public Boolean verifyOrderElements(String productName)
	{
	    Boolean result = productNames.stream().anyMatch(s->s.getText().equalsIgnoreCase(productName));
	    return result;
	}

}
