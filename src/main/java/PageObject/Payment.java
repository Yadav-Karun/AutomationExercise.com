package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import AbstractComponents.AbstractComponents;

public class Payment extends AbstractComponents{

	public Payment(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "div[class='form-row'] input[name='name_on_card']")
	WebElement cardName;

	@FindBy(css = "div[class='form-row'] input[name='card_number']")
	WebElement cardNumber;

	@FindBy(css = "div[class='form-row'] input[name='cvc']")
	WebElement cvc;

	@FindBy(css = "div[class='form-row'] input[name='expiry_month']")
	WebElement expiryMonth;

	@FindBy(css = "div[class='form-row'] input[name='expiry_year']")
	WebElement expiryYear;
	
	@FindBy(css = "button[id='submit']")
	WebElement pay;
	
	public confirmMessagePage details(String Name, String Number, String cardCVC, String cardMonth, String cardYear) {
		cardName.sendKeys(Name);
		cardNumber.sendKeys(Number);
		cvc.sendKeys(cardCVC);
		expiryMonth.sendKeys(cardMonth);
		expiryYear.sendKeys(cardYear);
		
		scrollIntoView(pay);
		pay.click();
		confirmMessagePage message = new confirmMessagePage(driver);
		return message;
	}
}
