package pagedetails;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBCreateAcc {
	WebDriver driver;

	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[5]/div/a/div")
	WebElement newAcc;
	
	@FindBy(xpath="//*[@id=\"_R_1cl2p4jikacppb6amH1_\"]")
	WebElement fname;
	@FindBy(xpath="//*[@id=\"_R_1kl2p4jikacppb6amH1_\"]")
	WebElement sname;
	@FindBy(xpath="//*[@id=\"_R_1cl2p4jikacppb6amH1_\"]")
	WebElement gender;
	@FindBy(xpath="//*[@id=\"_R_1cl2p4jikacppb6amH1_\"]")
	WebElement email;
	
	
	
	
	
	public FBCreateAcc (WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements (driver,this);
	}
	public void newAcClick()
	{
		newAcc.click();

	}
}
////*[@id="login_form"]/div/div[1]/div/div[5]/div/a/div