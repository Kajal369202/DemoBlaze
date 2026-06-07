package Test;



	import org.testng.annotations.Test;

	import Base.BaseClass1;

	import Page.CartPage;
	import Page.HomePage;
	import Page.LoginPage;

	public class CartPageTest extends BaseClass1 {

	    @Test
	    public void cartPageTest()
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
	    }
	}

