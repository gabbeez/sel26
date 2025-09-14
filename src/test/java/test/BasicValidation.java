package test;

import static org.testng.Assert.assertTrue;

import org.testng.Reporter;
import org.testng.annotations.Test;

import pom.Login;

public class BasicValidation extends BaseTest{

	@Test
	public void urlValidation() {
		String expectedResult = "https://www.facebook.com/";
		String actualResult = driver.getCurrentUrl();
		
		Reporter.log("Expected result = " + expectedResult);
		Reporter.log("Actual result = " + actualResult);
		
		assertTrue(actualResult.equals(expectedResult), "Mismatch in the application url, ");
	}
	
	@Test
	public void emailPlaceholderlValidation() {
		String expectedResult = "Email address or phone number";
		
		Login login = new Login(driver);
		String actualResult = login.getEmailPlaceholder();
		
		
		Reporter.log("Expected result = " + expectedResult);
		Reporter.log("Actual result = " + actualResult);
		
		assertTrue(actualResult.equals(expectedResult), "Mismatch in the email placeholder,");
	}
	
	@Test
	public void passwordPlaceholderlValidation() {
		String expectedResult = "Password";
		
		Login login = new Login(driver);
		String actualResult = login.getPasswordPlaceholder();
		
		
		Reporter.log("Expected result = " + expectedResult);
		Reporter.log("Actual result = " + actualResult);
		
		assertTrue(actualResult.equals(expectedResult), "Mismatch in the password placeholder,");
	}
	
	@Test
	public void welcomeMessageValidation() {
		String expectedResult = "Facebook helps you connect and share with the people in your life.";
		
		Login login = new Login(driver);
		String actualResult = login.getWelcomeMessage();
		
		
		Reporter.log("Expected result = " + expectedResult);
		Reporter.log("Actual result = " + actualResult);
		
		assertTrue(actualResult.equals(expectedResult), "Mismatch in the welcomeMessage,");
	}
}
