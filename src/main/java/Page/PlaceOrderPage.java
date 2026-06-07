package Page;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;

	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class PlaceOrderPage {

	    WebDriver driver;

	    public PlaceOrderPage(WebDriver driver) {

	        this.driver = driver;

	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(id="name")
	    WebElement name;

	    @FindBy(id="country")
	    WebElement country;

	    @FindBy(id="city")
	    WebElement city;

	    @FindBy(id="card")
	    WebElement card;

	    @FindBy(id="month")
	    WebElement month;

	    @FindBy(id="year")
	    WebElement year;

	    @FindBy(xpath="//button[text()='Purchase']")
	    WebElement purchase;

	    public void placeOrder() {

	        name.sendKeys("Kajal");

	        country.sendKeys("India");

	        city.sendKeys("Kochi");

	        card.sendKeys("123456");

	        month.sendKeys("May");

	        year.sendKeys("2026");

	        purchase.click();
	    }
	}

