package Page;



import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Samsung galaxy s6")
    WebElement samsungProduct;

    @FindBy(linkText = "Add to cart")
    WebElement addToCart;

    @FindBy(id = "cartur")
    WebElement cart;

    public void addProduct() {

        samsungProduct.click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(addToCart));

        addToCart.click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        alert.accept();
    }

    public void openCart() {

        cart.click();
    }

public void getLinkCount() {

    List<WebElement> links =
            driver.findElements(By.tagName("a"));

    System.out.println("Total Links : "
            + links.size());

    // Print all links
    for(WebElement link : links) {

        System.out.println(link.getText());
    }
}
}