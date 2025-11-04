package utilsLayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverManager {

	// Convert non Synchronized WebDriver into Synchronized WebDriver
	private static ThreadLocal<WebDriver> td = new ThreadLocal<WebDriver>();

	// Singleton Design Pattern
	private DriverManager() {

	}

	public static DriverManager getInstance() {
		return new DriverManager();
	}

	// Driver Factory concept
	public void setDriver(String driverName) {
		WebDriver driver = null;

		if (driverName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (driverName.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver",
					System.getProperty("user.dir") + "//allDrivers//msedgedriver.exe");
			driver = new EdgeDriver();
		} else if (driverName.equalsIgnoreCase("incognito")) {
			driver = new ChromeDriver(new ChromeOptions().addArguments("--incognito"));
		} else if (driverName.equalsIgnoreCase("headless")) {
			driver = new ChromeDriver(new ChromeOptions().addArguments("--headless"));
		} else {
			System.err.println("Please Enter valid browser driver name...");
		}

		td.set(driver);

	}

	public WebDriver getDriver() {
		return td.get();
	}
}
