package design.baseTestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;


// IRetryAnalyzer class is used to re-run test-cases that failed
public class testRetry implements IRetryAnalyzer{

	int count = 0;
	int maxTry = 1;
	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		if(count<maxTry) // Till this method return true it will keep re running test-case
		{
			count++;
			return true;
		}
		return false;
	}

}
