package utilsLayer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import IHelper.IDropdown;

public class Dropdown implements IDropdown {

	private Wait wait = new Wait();

	private Select getSelect(WebElement wb) 
	{
		return new Select(wait.visibilityOf(wb));
	}

	@Override
	public void selectByVisibleText(WebElement wb, String value) {
		getSelect(wb).selectByVisibleText(value);
	}

	@Override
	public void selectByValue(WebElement wb, String value) {

		getSelect(wb).selectByValue(value);
	}

	@Override
	public void selectByIndex(WebElement wb, int index) {
		getSelect(wb).selectByIndex(index);
	}

}
