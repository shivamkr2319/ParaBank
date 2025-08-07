package TestCases;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Page_classes.login_page;
import TestBase.BaseTest;



public class Login_pageTest extends BaseTest {

	
	
	@Test(dataProvider="dp")
	void login(String user, String pass)
	{
		login_page lp = new login_page(driver);
		lp.setUsername(user);
		lp.setPassword(pass);
		lp.clicklogin();
		
		String Actual = driver.getTitle();
		
		String Expected = "ParaBank | Customer Created";
		
		if(Actual.equals(Expected))
		{
			Assert.assertEquals(Actual, Expected , "Welcome");
			
			driver.findElement(By.xpath("//*[@id='leftPanel']/ul/li[8]/a")).click();
		}
		else
		{
			Assert.assertEquals(Actual, Expected , "Try With Valid Credentials");
			TakesScreenshot sc = (TakesScreenshot)driver;
			
			File source = lp.takescreenshot();
			File target = new File("C:\\Users\\Lenovo\\eclipse-workspace\\SDET\\src\\Basic_programs\\ParaBankFrameWork\\project_screenshot\\my.png");
			source.renameTo(target);
		}
	 }
	
	
	@DataProvider(name="dp")
	
	Object[][] login()
	{
		Object data[][]= {
				{"aman@12","aman123"},
				{"aman987","aman789"},
			};
		return data;
	}
}