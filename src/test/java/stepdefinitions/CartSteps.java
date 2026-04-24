package stepdefinitions;

import io.cucumber.java.en.Then;
import pages.CartPage;
import pages.ProductPage;
import utils.DriverFactory;

public class CartSteps {

    ProductPage productsPage = new ProductPage(DriverFactory.driver);
    CartPage cartPage = new CartPage(DriverFactory.driver);

    @Then("user adds and removes product from cart")
    public void user_adds_and_removes_product_from_cart() {
        productsPage.addProductToCart();
        productsPage.openCart();
        cartPage.removeProduct();
    }
}