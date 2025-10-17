package pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.Basebank;

public class Pom extends Basebank{

	@FindBy(name="username") WebElement Custname;
	@FindBy(name="password") WebElement Password;
	@FindBy(css="#loginPanel > form > div:nth-child(5) > input") WebElement Login;
	
	public Pom () {
		PageFactory.initElements(driver, this);
	}
	
	public void typename (String uname) {
		Custname.sendKeys(uname);
		}
	
public void typepassword (String pass) {
		Password.sendKeys(pass);
		}

public void Log() {
	Login.click();
	}
	}
