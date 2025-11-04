package TestLayer;

import org.testng.annotations.Test;

import pageLayer.RegisterPage;

public class RegisterPageTest {

	@Test
	public void validateRegisterNewUser() {
		RegisterPage registerPage = new RegisterPage();

		registerPage.registerNewUser("Mr.", "Ankit", "Patel", "Pune1", "Pune2", "Pune", "India", "MAHARASHTRA",
				"Indian", "112244", "ankit@gmail.com", "9090909", "909090", "Society User");
	}
}
