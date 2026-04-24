package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverFactory;

public class Hooks {

    @Before
    public void setup() {
        DriverFactory.initializeDriver();
        DriverFactory.driver.get("https://www.saucedemo.com");
    }

    @After
    public void tearDown() {
        try {
            Thread.sleep(3000); // Sleep for 3 seconds before closing
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        DriverFactory.driver.quit();
    }
}