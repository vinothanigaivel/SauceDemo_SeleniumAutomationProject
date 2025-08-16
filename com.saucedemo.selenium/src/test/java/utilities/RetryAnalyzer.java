package utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

	private int retryCount = 0;
	private static final int maxRetryCount = 0;
	private static final Logger logger = LogManager.getLogger(RetryAnalyzer.class.getName());

	public boolean retry(ITestResult result) {
		if (retryCount < maxRetryCount) {
			logger.warn("Retrying test: " + result.getName());
			retryCount++;
			return true;
		}
		return false;
	}

}
