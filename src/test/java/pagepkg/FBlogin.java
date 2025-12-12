package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBlogin {
	
	WebDriver driver;
	
	//with page factory
	@FindBy(id="email")WebElement fbmail;
	@FindBy(id="pass")WebElement fbpass;
	@FindBy(name="login")WebElement fblog;
	
	public FBlogin(WebDriver driver) { //constructor
		this.driver=driver;
		PageFactory.initElements(driver,this);   //initialize each web elements
	}
	
	public void setvalues(String email,String password) {
		fbmail.sendKeys(email);
		fbpass.sendKeys(password);
	}
	
	public void login() {
		fblog.click();
	}

}
