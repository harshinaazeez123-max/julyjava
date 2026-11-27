package pagedetails;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBLoginpage {
WebDriver driver;

@FindBy(name="email")
WebElement emailid;


@FindBy(name="pass")
WebElement pass;

////*[@id="login_form"]/div/div[1]/div/div[3]/div/div/div
@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div")
WebElement  login;

public FBLoginpage(WebDriver driver)
{
	this.driver= driver;
	PageFactory.initElements (driver,this);
}
 public void setValues(String EID,String PSWD) throws InterruptedException
 {
	Thread.sleep(1000);
	emailid.sendKeys(EID);
	pass.sendKeys(PSWD);
 }
 public void loginB()
 {
	 login.click();
 }


}
////*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div