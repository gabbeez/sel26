package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {

	private WebDriver driver;
	
	@CacheLookup
	@FindBy(id = "email")
	WebElement email;
	
	@CacheLookup
	@FindBy(xpath = "//h2[@class='_8eso']")
	WebElement welMsg;
	
	@CacheLookup
	@FindBy(id = "pass")
	WebElement passwd;
	
	public Login(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void enterUsername(String username) {
		email.clear();
		email.sendKeys(username);
	}
	
	public String getEmailPlaceholder() {
		return email.getDomAttribute("Placeholder");
	}
	
	public void enterPassword (String password) {
		passwd.clear();
		passwd.sendKeys(password);
	}
	
	public String getPasswordPlaceholder() {
		return passwd.getDomAttribute("Placeholder");
	}
	
	public String getWelcomeMessage() {
		return welMsg.getText();
	}
}
