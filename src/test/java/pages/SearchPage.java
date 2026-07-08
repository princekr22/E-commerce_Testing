package pages;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

//import utils.WaitUtils;

public class SearchPage extends BasePage{

	public SearchPage(WebDriver driver) {
		super(driver);
	}

    @FindBy(xpath="(//li[contains(@class,'product-base')])[1]")
    WebElement firstProduct;

    public void selectFirstProduct() throws InterruptedException {

//        WaitUtils.waitForElementClickable(driver, firstProduct);
    	Thread.sleep(3000);
        firstProduct.click();

        // switch to product tab
        Set<String> windows = driver.getWindowHandles();

        for(String window : windows) {

            driver.switchTo().window(window);
        }
    }
}