package utilities;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

public class AnnotationTransformer implements IAnnotationTransformer{
	
	/**
	 * This method is used to set the RetryAnalyzer for failed tests. It allows
	 * TestNG to retry failed tests automatically.
	 *
	 * @param annotation      The ITestAnnotation instance for the test method.
	 * @param testclass       The class of the test method.
	 * @param testConstructor The constructor of the test class.
	 * @param testMethod      The method of the test class.
	 */
	
	public void transform(ITestAnnotation annotation, Class testclass, Constructor testConstructor, Method testMethod) {
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
	}
	
}
