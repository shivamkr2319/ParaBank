package Page_classes;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;

public class login_page {
	
	WebDriver driver;
	
	//Constructor
	 public login_page(WebDriver driver)
	 {
		 this.driver=driver;
	 }
   //Locators
	 By txt_username = By.xpath("//*[@id=\"loginPanel\"]/form/div[1]/input");
	 
	 By txt_password = By.xpath("//*[@id=\"loginPanel\"]/form/div[2]/input");
	 
	 By btn_login = By.xpath("//*[@id=\"loginPanel\"]/form/div[3]/input");
	 
	 By btn_logout = By.xpath("//*[@id=\"leftPanel\"]/ul/li[8]/a");
	 
	 By area_screenshot = By.xpath("//*[@id=\"rightPanel\"]");
	 
	 //Action
	 
	 public void setUsername(String User)
	 {
		driver.findElement(txt_username).sendKeys(User); 
	 }
	 
	 public void setPassword(String passw)
	 {
		 driver.findElement(txt_password).sendKeys(passw);
	 }
	 public void clicklogin()
	 {
		 driver.findElement(btn_login).click();
	 }
	 public void clicklogout()
	 {
		 driver.findElement(btn_logout).click();
	 }
	 public File takescreenshot()
	 {
		 return (driver.findElement(area_screenshot).getScreenshotAs(OutputType.FILE));
	 }
	 
}
