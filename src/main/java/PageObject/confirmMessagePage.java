package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import AbstractComponents.AbstractComponents;

public class confirmMessagePage extends AbstractComponents{

	public confirmMessagePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[text()='Congratulations! Your order has been confirmed!']")
	WebElement message;
	
	@FindBy (css= "a[class='btn btn-primary']")
	WebElement continueButton;
	
	@FindBy (css= "a[href='/logout']")
	WebElement logOut;
	
	public String confirmationMessage() throws InterruptedException {
		String actualMessage = message.getText();
		return actualMessage;
	}
	
	public void logOutAccount() {
		continueButton.click();
		logOut.click();
	}
}
