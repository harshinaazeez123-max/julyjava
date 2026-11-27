package pagedetails;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBForgotPSWD {
	WebDriver driver;

	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[4]/div/a/div")
	WebElement Fpass;
	@FindBy(xpath="//*[@id=\"_r_2_\"]")
	WebElement Mid;
	
	@FindBy(xpath="//*[@id=\"mount_0_0_g1\"]/div/div[1]/div/div[2]/div/div/div[1]/div[1]/div/div/div/div[1]/div[1]/div/div/div/div/div/div[1]/div[3]/div/div/div/div/div/div/div/div")
	WebElement Bc;
	public FBForgotPSWD(WebDriver driver)
	{
	this.driver= driver;
	PageFactory.initElements (driver,this);
	}
	public void ForgotClick()
	{
		Fpass.click();

	}
	public void setvalues(String ID) throws InterruptedException
	{
		Thread.sleep(1000);
		Mid.sendKeys(ID);
	}
	public void ContinueClick()
	{
		Bc.click();

	}
}

//"//*[@id=\"mount_0_0_7N\"]/div/div[1]/div/div[2]/div/div/div[1]/div[1]/div/div/div/div[1]/div[1]/div/div/div/div/div/div[1]/div[3]/div/div/div/div/div/div/div/div/div[2]
	////*[@id="mount_0_0_od"]/div/div[1]/div/div[2]/div/div/div[1]/div[1]/div/div/div/div[1]/div[1]/div/div/div/div/div/div[1]/div[3]/div/div/div/div/div/div/div/div