package BaseLayer;

import java.time.Duration;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import utilsLayer.DriverManager;
import utilsLayer.Webdriver;

public class BaseTest {

	@Parameters({ "browserName" })
	@BeforeTest
	public void setup(String browserName) {
		DriverManager.getInstance().setDriver(browserName);

		Webdriver webdriver = new Webdriver();

		webdriver.get("https://copyright.gov.in/UserRegistration/frmNewUser.aspx");
		webdriver.implicitlyWait(Duration.ofSeconds(30));
		webdriver.pageLoadTimeout(Duration.ofSeconds(30));
		webdriver.maximize();
		// webdriver.deleteAllCookies();
	}

	@AfterTest
	public void tearDown() {
		// new Webdriver().quit();
	}

}
