package TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import ankuragupta.swaglabs.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.cdimascio.dotenv.Dotenv;

public class BaseTest {

	public WebDriver driver;
	public LandingPage landingPage;
	// Sauce Demo login: from src/test/resources/.env, or from environment variables on GitHub
	protected static final Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
	private String url;

	public WebDriver initializeDriver() throws IOException
	{
		Properties prop = new Properties();
		String env=System.getProperty("env", "qa").toLowerCase();
		try (FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
				+ "/src/test/resources/"+env+".properties")) {
			prop.load(fis);
		}
		url = System.getProperty("url", prop.getProperty("url"));

		String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("browser");
		//prop.getProperty("browser");

		if (browserName.contains("chrome")) {
			ChromeOptions options = new ChromeOptions();
			// Chrome's "Change your password" breach warning (secret_sauce is a known leaked password) blocks clicks
			Map<String, Object> prefs = new HashMap<String, Object>();
			prefs.put("profile.password_manager_leak_detection", false);
			options.setExperimentalOption("prefs", prefs);
			WebDriverManager.chromedriver().setup();
			if (browserName.contains("headless")) {
				options.addArguments("--headless=new"); // Runs Chrome without a UI
				options.addArguments("--no-sandbox"); // Bypasses OS security model (required in many containers)
				options.addArguments("--disable-dev-shm-usage"); // Overcomes limited resource problems in Linux
				options.addArguments("--window-size=1920,1080");
			}
			driver = new ChromeDriver(options);
		} else if (browserName.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			// Firefox
		} else if (browserName.equalsIgnoreCase("edge")) {
			// Edge
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		} else {
			throw new IllegalArgumentException("Unknown browser: " + browserName);
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// maximizing headless Chrome shrinks the window
		if (!browserName.contains("headless")) {
			driver.manage().window().maximize();
		}
		return driver;
	}

	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
	{
		File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	}

	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException
	{
		driver = initializeDriver();
		landingPage = new LandingPage(driver);
		landingPage.goTo(url);
		return landingPage;
	}

	@AfterMethod(alwaysRun=true)
	public void tearDown()
	{
		if (driver != null) {
			driver.quit();
		}
	}
}


