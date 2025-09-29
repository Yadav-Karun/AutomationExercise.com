package Testcases;

import java.io.File;
import java.io.IOException;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import InputData.TestInput;
import PageObject.CatalogPage;
import PageObject.LoginPage;
import PageObject.Payment;
import PageObject.checkOutPage;
import PageObject.confirmMessagePage;
import PageObject.orderVerificationPage;
import TestComponents.BaseTest;

public class AutomationExercise_TestCases extends BaseTest {

	@Test(dataProvider = "sendData")
	public void seleniumConcepts(TestInput input) throws IOException, InterruptedException {
		LoginPage signIn = loginPage();
		signIn.goToURL(input.getWebURL());

		CatalogPage catalog = signIn.signInDetails(input.getEmailID(), input.getPassword());
		catalog.addProductInCart(input.getAddToCart());

		orderVerificationPage verifyCartProduct = catalog.goToVerificationPage();
		verifyCartProduct.verifyProduct(input.getAddToCart());
		checkOutPage placeorder = verifyCartProduct.checkOutPage();
		Payment cardDetails = placeorder.order();
		confirmMessagePage message = cardDetails.details(input.getCardName(), input.getCardNumber(), input.getCvc(),
				input.getExpiryMonth(), input.getExpiryYear());
		String actualMessage = message.confirmationMessage();

		Assert.assertTrue((input.getExpectedMessage()).equals(actualMessage));
		message.logOutAccount();
	}

	@DataProvider()
	public Object[][] sendData() throws IOException {
		List<TestInput> data = getJsonData(System.getProperty("user.dir") + File.separator + "src" + File.separator
				+ "test" + File.separator + "java" + File.separator + "InputData" + File.separator + "Input.json");
		Object[][] result = new Object[data.size()][1];
		for (int i = 0; i < data.size(); i++) {
			result[i][0] = data.get(i);
		}
		return result;
	}
}
