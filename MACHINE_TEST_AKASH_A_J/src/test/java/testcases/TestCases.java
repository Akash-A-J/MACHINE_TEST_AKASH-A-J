package testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.TestBase;
import pages.Addproduct;
import pages.LoginTest;
import pages.SellerDashboard;
import pages.Wrong;
import utility.ExcelUtility;

public class TestCases extends TestBase{
	//createing objects of the pages
	LoginTest obj;
	SellerDashboard sobj;
	Wrong wobj;
	Addproduct aobj;
	@BeforeClass
	public void setup() {
		obj=new LoginTest(driver);
		sobj=new SellerDashboard(driver);
		wobj=new Wrong(driver);
		aobj=new Addproduct(driver);
	}
	@Test
	//test case for Wrong password
	public void tc_001() throws IOException {
		wobj.wsignup();
		wobj.wusrname(ExcelUtility.readExcel(1, 0));
		wobj.wpassw(ExcelUtility.readExcel(1, 1));
		wobj.wclksignin();
	}
	@Test
	//testcase for correct password
	public void tc_002() throws IOException {
//		obj.signup();
		obj.usrname(ExcelUtility.readExcel(0, 0));
		obj.passw(ExcelUtility.readExcel(0, 1));
		obj.clksignin();
	}
	@Test
	//testcase for checking the dashboard for seller products
	public void tc_003() {
		Assert.assertTrue(sobj.dashview());
		sobj.dashclk();
	}
	@Test 
	//testcase for adding a new product
	public void tc_004() {
		aobj.addprobtn();
		aobj.prdname("CMF");
		aobj.cat("earbuds");
		aobj.tag("Best Seller!");
		aobj.des("the best selling and user favorite ear buds");
		aobj.price("3000");
		aobj.dis("3");
	}
}
