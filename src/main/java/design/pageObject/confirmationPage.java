package design.pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import design.AbstractComponenets.AbstractComponent;

public class confirmationPage extends AbstractComponent{
       
	WebDriver driver;
	public confirmationPage(WebDriver driver)
	{
		//Initialization code
		// To pass driver to parent class use SUPER
		super(driver);
		this.driver = driver;
		// Now to initialize all elements 
		PageFactory.initElements(driver, this);
	}
	@FindBy(css=".hero-primary")
	WebElement confirmMessage;
	
	public String confirmationMessage()
	{
		return confirmMessage.getText();
	}
}
