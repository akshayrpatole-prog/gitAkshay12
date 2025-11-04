package utilsLayer;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import IHelper.IWait;

public class Wait implements IWait {

	private WebDriver driver;

	public Wait() {
		driver = DriverManager.getInstance().getDriver();

	}

	public WebDriverWait getWait() {
		return new WebDriverWait(driver, Duration.ofSeconds(30));
	}

	@Override
	public WebElement visibilityOf(WebElement wb) {
		return getWait().until(ExpectedConditions.visibilityOf(wb));
	}

	@Override
	public WebElement elementToBeClickable(WebElement wb) {
		return getWait().until(ExpectedConditions.elementToBeClickable(wb));
	}

	@Override
	public List<WebElement> visibilityOfAllElements(List<WebElement> listwb) {
		return getWait().until(ExpectedConditions.visibilityOfAllElements(listwb));
	}

}
