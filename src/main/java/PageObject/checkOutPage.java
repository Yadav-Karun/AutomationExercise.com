package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import AbstractComponents.AbstractComponents;

public class checkOutPage extends AbstractComponents {

	public checkOutPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
	}

	@FindBy(css = "a[href='/payment']")
	WebElement placeOrder;
	
	public Payment order() {
		scrollIntoView(placeOrder);
		placeOrder.click();
		
		Payment paymentDetails = new Payment(driver);
		return paymentDetails;
	}
}
