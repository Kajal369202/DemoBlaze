package Test;



	import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseClass;


	import Page.HomePage;
	import Page.LoginPage;


	public class HomePageTest extends BaseClass {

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
 