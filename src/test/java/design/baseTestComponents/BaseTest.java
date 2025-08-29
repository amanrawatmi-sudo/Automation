package design.baseTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import design.pageObject.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
    public WebDriver driver;
    public LandingPage landingPage;
	public WebDriver initializeDriver() throws IOException
	{
		// How to setup properties to global level
		Properties prop = new Properties();// class used to load property files
		// Java have a class that can change the file to input stream 
		FileInputStream fil = new FileInputStream(System.getProperty("user.dir")+"//src//test//java//design//resources//GlobalData.properties");
		// System.getProperty("user.dir") :- this will get the system project path automatically
		// When we load then this method will parse this property file and extract all the key value pairs.
		prop.load(fil);
		String browserName = System.getProperty("browser")!=null?System.getProperty("browser"):prop.getProperty("browser");
		//prop.getProperty("browser");
		if(browserName.equals("chrome")) {
		WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        
	}else if(browserName.equals("firefox"))
		{
		//FireFox
		System.setProperty("webdriver.gecko.driver", "C:/Tools/geckodriver.exe");
        driver = new FirefoxDriver();
		
	}
	else if(browserName.equals("edge"))
	{
	//Edge
		System.setProperty("webdriver.edge.driver", "C:/Tools/msedgedriver.exe");
	  driver = new EdgeDriver();
}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver;
	}
	
	//To convert json to string to hashmap
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		// Read Json to string
		
		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
		
		// String to json : Jackson data bind
		ObjectMapper mapper = new ObjectMapper();
		// Using ObjectMapper class object to use its method called readValue that can read the string and convert it into hashmap
		//jsonContent, new TypeReference<List<HashMap<String,String>>> :- In this first value is our file that we are converting json to string and second is the output file that we will get : a list of hashmap
		// we will get like this :- {{map}, {map1}}
		
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
		} );
		return data;
	}
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
		
	}
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException
	{
		driver = initializeDriver();
		landingPage = new LandingPage(driver);
        landingPage.goTo();
        return landingPage;
	}
	@AfterMethod(alwaysRun=true)
	public void tearDown()
	{
		driver.close();
	}
}
