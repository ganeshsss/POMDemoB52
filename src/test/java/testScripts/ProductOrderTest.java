package testScripts;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.TestBase;
import pages.CartPage;
import pages.ProductListPage;
import pages.loginpage;

public class ProductOrderTest {
	
	WebDriver driver;
	loginpage loginPage;
	ProductListPage listPage;
	CartPage cartpage;
	
	@BeforeTest
	public void setup() {
		TestBase.initDriver();
		driver = TestBase.getDriver();
		TestBase.openUrl("https://www.saucedemo.com/");
		loginPage = new loginpage(driver);
		listPage = new ProductListPage(driver);
		cartpage = new CartPage(driver);
		
	}
	
	@Test(priority =1)
	public void validlogintest() {
		loginPage.loginIntoApp("standard_user", "secret_sauce");
	}
	
	@Test(priority =2)
	public void addItemTest() {
		listPage.addITems("Sauce Labs Backpack", "Sauce Labs Bike Light");
		listPage.navigateToCartPage();
		Assert.assertTrue(cartpage.isItemsAdded());
	}
	
	@Test(priority =3)
	public void chkoutorderTest() {
		cartpage.chkoutOrder();
		
	}
	
	@AfterTest
	public void closeapp() {
		TestBase.tearDown();
	}

}
