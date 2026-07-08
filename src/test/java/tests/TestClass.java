package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchPage;

public class TestClass extends BaseClass {

    @Test
    public void test() throws Exception {

        HomePage hp = new HomePage(driver);
        hp.searchProduct("women sneakers");

        SearchPage sp = new SearchPage(driver);
        sp.selectFirstProduct();

        ProductPage pp = new ProductPage(driver);
        pp.selectSizeAndAddToCart();
        pp.openCartPage();

        CartPage cp = new CartPage(driver);
        cp.updateFirstProductQuantity("10");
    }
}