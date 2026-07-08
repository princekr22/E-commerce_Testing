package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

//import utils.WaitUtils;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}

    // Search bar locator
    @FindBy(xpath = "//input[@placeholder='Search for products, brands and more']")
    WebElement searchBox;

    // Method to search product
    public void searchProduct(String productName) throws InterruptedException {

//        WaitUtils.waitForVisibility(driver, searchBox);
    	Thread.sleep(3000);
        searchBox.clear();
        searchBox.sendKeys(productName);
        searchBox.sendKeys(Keys.ENTER);

    }
}