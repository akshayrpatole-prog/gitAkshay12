package pageLayer;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import BaseLayer.BaseClass;
import utilsLayer.Radiobutton;

public class RegisterPage extends BaseClass {

	@FindBy(name = "ctl00$ContentPlaceHolder1$ddlTitle")
	private WebElement title;	

	@FindBy(name = "ctl00$ContentPlaceHolder1$txtFName")
	private WebElement name;

	@FindBy(name = "ctl00$ContentPlaceHolder1$txtLName")
	private WebElement surname;

	@FindBy(name = "ctl00$ContentPlaceHolder1$txtAddress")
	private WebElement address1;

	@FindBy(name = "ctl00$ContentPlaceHolder1$txtAddress2")
	private WebElement address2;

	@FindBy(name = "ctl00$ContentPlaceHolder1$txtCity")
	private WebElement city;

	@FindBy(name = "ctl00$ContentPlaceHolder1$ddlCountry")
	private WebElement country;

	@FindBy(name = "ctl00$ContentPlaceHolder1$ddlState")
	private WebElement state;

	@FindBy(name = "ctl00$ContentPlaceHolder1$txtNationality")
	private WebElement nationality;

	@FindBy(name = "ctl00$ContentPlaceHolder1$txtPinCode")
	private WebElement pincode;

	@FindBy(name = "ctl00$ContentPlaceHolder1$txtEmail")
	private WebElement emailId;

	@FindBy(name = "ctl00$ContentPlaceHolder1$txtPhoneNumber")
	private WebElement phoneNumber;

	@FindBy(name = "ctl00$ContentPlaceHolder1$txtMobileNum")
	private WebElement mobileNumber;

	@FindBys(@FindBy(xpath = "//input[@name='ctl00$ContentPlaceHolder1$UserType']/following-sibling::label"))
	private List<WebElement> listRadiobutton;

	public RegisterPage() {
		PageFactory.initElements(driver, this);
	}

	public void registerNewUser(String Title, String Name, String Surname, String Address1, String Address2,
			String City, String Country, String State, String Nationality, String Pincode, String email,
			String PhoneNumber, String MobileNumber, String userType) {

		dropdown.selectByVisibleText(title, Title);
		element.sendKeys(name, Name);
		element.sendKeys(surname, Surname);
		element.sendKeys(address1, Address1);
		element.sendKeys(address2, Address2);
		element.sendKeys(city, City);
		dropdown.selectByVisibleText(country, Country);
		dropdown.selectByVisibleText(state, State);

		element.clear(nationality);
		element.sendKeys(nationality, Nationality);
		element.sendKeys(pincode, Pincode);
		element.sendKeys(emailId, email);
		element.sendKeys(phoneNumber, PhoneNumber);
		element.sendKeys(mobileNumber, MobileNumber);
		radioButton.selectValue(listRadiobutton, userType);

	}

}
