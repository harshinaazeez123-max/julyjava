package testdetails;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pagedetails.FBCreateAcc;
import pagedetails.FBForgotPSWD;
import pagedetails.FBLoginpage;

public class FBTestdetails {

	WebDriver driver;
	String url="https://www.facebook.com/";
	@BeforeClass
	public void envsetup()
	{
		System.out.println("hi");
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
	}
	@Test
	public void testmethod() throws InterruptedException
	{
		FBLoginpage ob= new FBLoginpage(driver);
		ob.setValues("Harshina", "abc123");
		ob.loginB();
	
		FBForgotPSWD ob2= new FBForgotPSWD(driver);
		ob2.ForgotClick();
		ob2.setvalues("harshina");
		//ob2.ContinueClick();
		
		driver.navigate().back();
		FBCreateAcc ob3= new FBCreateAcc(driver);
		ob3.newAcClick();
		
		
	}
	
	
}
