package PageObject;

import java.util.ArrayList;
import java.util.List;
import org.testng.Assert;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import AbstractComponents.AbstractComponents;

public class orderVerificationPage extends AbstractComponents {

	public orderVerificationPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "table[id='cart_info_table'] td[class='cart_description'] a")
	List<WebElement> productList;

	@FindBy(css = "a[class='btn btn-default check_out']")
	WebElement checkOutButton;

	public List<String> cartProductName() {
		List<String> orderList = new ArrayList<>();
		for (WebElement product : productList) {
			orderList.add(product.getText());
		}
		return orderList;
	}

	public void verifyProduct(List<String> addToCart) {
		List<String> inCartProducts = cartProductName();

		List<String> errors = new ArrayList<>();

		// Check missing products
		for (String product : addToCart) {
			if (inCartProducts.stream().noneMatch(p -> p.equalsIgnoreCase(product))) {
				errors.add("Missing: " + product);
			}
		}

		// Check unexpected products
		for (String productInCart : inCartProducts) {
			if (addToCart.stream().noneMatch(p -> p.equalsIgnoreCase(productInCart))) {
				errors.add("Unexpected: " + productInCart);
			}
		}

		// Fail at the end with all mismatches
		if (!errors.isEmpty()) {
			Assert.fail("Cart validation failed:\n" + String.join("\n", errors));
		}
	}

	public checkOutPage checkOutPage() {
		checkOutButton.click();

		checkOutPage checkOut = new checkOutPage(driver);
		return checkOut;
	}
}
