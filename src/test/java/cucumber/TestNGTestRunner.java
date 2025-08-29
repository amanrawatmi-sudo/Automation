package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/cucumber", glue="design.stepDefinitions", tags = "@regression", monochrome=true,plugin= {"html:target/cucumber.html"})
// monochorme attribute is used to get results in readable format
// plugin consist of key value pair. key is which format we want for report and value is where to store

//cucumber will not be able to scan testng assertions and libraries so we use "AbstractTestNGCucumberTests"
// cucumber can run Junit code directly but not Testng code
public class TestNGTestRunner extends AbstractTestNGCucumberTests{

}
