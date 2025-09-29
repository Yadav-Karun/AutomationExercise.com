package PageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import AbstractComponents.AbstractComponents;

public class CatalogPage extends AbstractComponents {

	public CatalogPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "div[class='features_items'] div[class='productinfo text-center']")
	List<WebElement> allProducts;

	@FindBy(css = "div[class='modal-dialog modal-confirm'] button")
	WebElement continueShoping;

	@FindBy(css = "li a[href='/view_cart']")
	WebElement cartLink;
	
	public void addProductInCart(List<String> addToCart) throws InterruptedException {
		for (String desireProduct : addToCart) {
			boolean added = false;
			for (WebElement product : allProducts) {
				String productName = product.findElement(By.tagName("p")).getText();
				if (productName.contains(desireProduct)) {
					WebElement productFound = product
							.findElement(By.cssSelector("a[class='btn btn-default add-to-cart']"));
					scrollIntoView(product);
					productFound.click();

					customWaitInSeconds(2);
					scrollIntoView(continueShoping);
					continueShoping.click();
					added = true;
					break;
				}
			}
			if (!added) {
				System.out.println("⚠️ Product not found: " + desireProduct);
			}
		}
	}

	public orderVerificationPage goToVerificationPage() {
		cartLink.click();
		orderVerificationPage productVerification = new orderVerificationPage(driver);
		return productVerification;
	}
}
