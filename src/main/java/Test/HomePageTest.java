package Test;



	import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

	import Base.BaseClass1;

	import Page.HomePage;
	import Page.LoginPage;


	public class HomePageTest extends BaseClass1 {

	    @Test(priority=1)
	    public void homePageTest()
	            throws Exception {

	        LoginPage lp =
	                new LoginPage(driver);

	        lp.login("kajalkaju", "hridhu12345678");

	        HomePage hp =
	                new HomePage(driver);
	        hp.getLinkCount();
	        hp.addProduct();
	    }
	}
 