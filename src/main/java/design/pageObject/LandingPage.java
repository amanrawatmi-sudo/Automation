package design.pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import design.AbstractComponenets.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	public LandingPage(WebDriver driver)
	{
		//Initialization code
		// To pass driver to parent class use SUPER
		super(driver);
		this.driver = driver;
		// Now to initialize all elements 
		PageFactory.initElements(driver, this);
	}
	
//	WebElement email=driver.findElement(By.id("userEmail"));
//	WebElement password=driver.findElement(By.id("userPassword"));
//	WebElement submit=driver.findElement(By.id("login"));
	
	//Page Factory
	// Construction of this element begins when we call this method:- initElements
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordElement;
	
	@FindBy(id="login")
	WebElement submit;
	//ng-tns-c4-4 ng-star-inserted ng-trigger ng-trigger-flyInOut ngx-toastr toast-error
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	//Action Method
	
	public String getErrorMessage()
	{
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public productCatalogue loginApplication(String email, String password)
	{
      userEmail.sendKeys(email);
      passwordElement.sendKeys(password);
      submit.click();
      productCatalogue productsCatalogue = new productCatalogue(driver);
      return productsCatalogue;
}
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
}
