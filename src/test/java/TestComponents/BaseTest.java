package TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import InputData.TestInput;
import PageObject.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	protected static ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();

	public void initializeDriver() throws IOException {
		Properties properties = new Properties();
		FileInputStream browserPath = new FileInputStream(
				System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator
						+ "java" + File.separator + "Resources" + File.separator + "GlobalData.Properties");

		properties.load(browserPath);
		String browserName = properties.getProperty("Browser");

		WebDriver driver;
		switch (browserName) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;

		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			break;

		case "edge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;

		default:
			throw new IllegalArgumentException("Unsupported browser: " + browserName);
		}

		// Setting driver as ThreadLocal driver
		threadLocalDriver.set(driver);
		driver.manage().window().maximize();
	}

	// Returning ThreadLocal driver
	public static WebDriver getDriver() {
		return threadLocalDriver.get();
	}

	@BeforeMethod
	public void startSetUp() throws IOException {
		initializeDriver();
	}

	public LoginPage loginPage() {
		LoginPage login = new LoginPage(getDriver());
		return login;
	}

	// Read Data from JSON file
	public List<TestInput> getJsonData(String filePath) throws IOException {
		String jsonData = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);

		ObjectMapper mapper = new ObjectMapper();
		List<TestInput> data = mapper.readValue(jsonData, new TypeReference<List<TestInput>>() {
		});
		return data;
	}

	public static String getScreenshot(String testCaseName) throws IOException {
		TakesScreenshot screenshot = (TakesScreenshot) getDriver();
		File source = screenshot.getScreenshotAs(OutputType.FILE);

		String folderPath = System.getProperty("user.dir") + File.separator + "screenshot";
		// Ensure folder exists
		new File(folderPath).mkdirs();

		String fullPath = folderPath + File.separator + testCaseName + ".png";
		File destination = new File(fullPath);
		FileUtils.copyFile(source, destination);
		return testCaseName + ".png";
	}

	@AfterMethod(alwaysRun = true)
	public void endSetUp() {
		if (getDriver() != null) {
			getDriver().quit();
			threadLocalDriver.remove();
		}
	}
}
