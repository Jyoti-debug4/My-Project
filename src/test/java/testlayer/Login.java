package testlayer;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Basebank;
import pom.Pom;

public class Login extends Basebank {
Pom pom;
	public Login () {
		
		super();
		
	}
	@BeforeMethod
	public void openbrowser() {
		setup();
		pom=new Pom();
	}
	@Test
	public void Banklogin() {
		pom.typename("Roicians");
		pom.typepassword("Testing#1");
		pom.Log();
	}
}
