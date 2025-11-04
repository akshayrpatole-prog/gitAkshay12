package BaseLayer;

import org.openqa.selenium.WebDriver;

import utilsLayer.DriverManager;
import utilsLayer.Dropdown;
import utilsLayer.Element;
import utilsLayer.Radiobutton;

public class BaseClass {
	protected WebDriver driver;
	protected Element element;
	protected Dropdown dropdown;
	protected Radiobutton radioButton;

	public BaseClass() {
		driver = DriverManager.getInstance().getDriver();
		element = new Element();
		dropdown = new Dropdown();
		radioButton = new Radiobutton();
	}
	
}
