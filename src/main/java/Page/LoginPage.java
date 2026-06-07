 

 package Page;

 import org.openqa.selenium.WebDriver;
 import org.openqa.selenium.WebElement;

 import org.openqa.selenium.support.FindBy;
 import org.openqa.selenium.support.PageFactory;

 public class LoginPage {

     WebDriver driver;

     public LoginPage(WebDriver driver) {

         this.driver = driver;

         PageFactory.initElements(driver, this);
     }

     @FindBy(id="login2")
     WebElement loginBtn;

     @FindBy(id="loginusername")
     WebElement username;

     @FindBy(id="loginpassword")
     WebElement password;

     @FindBy(xpath="//button[text()='Log in']")
     WebElement loginClick;

     public void login(String user, String pass)
             throws InterruptedException {

         loginBtn.click();

         Thread.sleep(2000);

         username.sendKeys(user);

         password.sendKeys(pass);

         loginClick.click();

         Thread.sleep(3000);
     }
 }