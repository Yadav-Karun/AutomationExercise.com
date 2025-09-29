package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import AbstractComponents.AbstractComponents;

public class LoginPage extends AbstractComponents{

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "input[name='email']")
	WebElement emailDetails;

	@FindBy(css = "input[name='password']")
	WebElement passwordDetails;

	@FindBy(css = "form[action='/login'] button[type='submit']")
	WebElement signIn;

	public void goToURL(String URL) {
		driver.get(URL);
	}

	public CatalogPage signInDetails(String Mail, String password) {
		emailDetails.sendKeys(Mail);
		passwordDetails.sendKeys(password);
		signIn.click();
		
		CatalogPage catalog = new CatalogPage(driver);
		return catalog;
	}
}
