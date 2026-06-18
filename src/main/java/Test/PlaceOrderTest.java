package Test;



	import org.testng.annotations.Test;

import Base.BaseClass;
import Base.BaseClass1;

	import Page.CartPage;
	import Page.HomePage;
	import Page.LoginPage;
	import Page.PlaceOrderPage;

	public class PlaceOrderTest extends BaseClass {

	    @Test
	    public void placeOrderTest()
	            throws Exception {

	        LoginPage lp =
	                new LoginPage(driver);

	        lp.login("kajalkaju", "hridhu12345678");

	        HomePage hp =
	                new HomePage(driver);

	        hp.addProduct();

	        hp.openCart();

	        Thread.sleep(2000);

	        CartPage cp =
	                new CartPage(driver);

	        cp.clickPlaceOrder();

	        Thread.sleep(2000);

	        PlaceOrderPage po =
	                new PlaceOrderPage(driver);

	        po.placeOrder();
	    }
	}

