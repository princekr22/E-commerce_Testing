package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

//import utils.WaitUtils;

public class ProductPage extends BasePage{

	public ProductPage(WebDriver driver) {
		super(driver);
	}
    // all size buttons
    @FindBy(xpath="//div[@class='size-buttons-size-buttons']//button")
    List<WebElement> sizes;

    @FindBy(xpath="//div[contains(text(),'ADD TO BAG')]")
    WebElement addToBag;

    @FindBy(xpath="//span[contains(text(),'Bag')]")
    WebElement bag;

    public void selectSizeAndAddToCart() throws InterruptedException {

        for(WebElement size : sizes) {

            if(size.isEnabled()) {

                size.click();

//                WaitUtils.waitForElementClickable(driver, addToBag);
                Thread.sleep(3000);
                addToBag.click();

                break;
            }
        }
    }

    public void openCartPage() throws InterruptedException {

//        WaitUtils.waitForElementClickable(driver, bag);
    	Thread.sleep(3000);
        bag.click();
    }
}