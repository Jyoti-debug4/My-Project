package base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Basebank {

public static	Properties prop=new Properties();
	public static WebDriver driver;
	public Basebank () {
	try {
	FileInputStream file=new FileInputStream("C:\\Users\\Jyoti\\eclipse-workspace\\ParaBank\\src\\test\\java\\base\\Config.properties");
	prop.load(file);
	}
	catch(FileNotFoundException e)  {
		
		e.getStackTrace();
	}
	catch (IOException e1) {
		e1.getStackTrace();
	}
	}

public static void setup() {
	
	String browsername=prop.getProperty("browser");
	if(browsername.equals("Chrome")) {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
	}	
	else if(browsername.equals("Firefox")) {
		
	WebDriverManager.firefoxdriver().setup();
	
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
	driver.get(prop.getProperty("url"));
	}
}








