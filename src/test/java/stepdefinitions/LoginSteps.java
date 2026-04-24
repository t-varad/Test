package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.DriverFactory;
import utils.ExcelUtils;

public class LoginSteps {

    LoginPage loginPage = new LoginPage(DriverFactory.driver);

    @Given("user enters login credentials")
    public void user_enters_login_credentials() {

        String username = ExcelUtils.getCellData(
                "src/test/resources/testdata.xlsx",
                "Login",
                1,
                0
        );

        String password = ExcelUtils.getCellData(
                "src/test/resources/testdata.xlsx",
                "Login",
                1,
                1
        );

        loginPage.login(username, password);
    }
}