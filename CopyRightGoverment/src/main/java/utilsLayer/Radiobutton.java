package utilsLayer;

import java.util.List;

import org.openqa.selenium.WebElement;

import IHelper.IRadiobutton;

public class Radiobutton implements IRadiobutton {

	private Wait wait = new Wait();

	@Override
	public void selectValue(List<WebElement> listWb, String expectedValue) {

		for (WebElement value : wait.visibilityOfAllElements(listWb)) {
			if (value.getText().equalsIgnoreCase(expectedValue)) {
				wait.elementToBeClickable(value).click();
				break;
			}

		}
	}

}
