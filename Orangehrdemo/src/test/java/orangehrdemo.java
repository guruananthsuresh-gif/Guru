import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class orangehrdemo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver(); // used in Selenium to launch a Chrome browser instance.
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); // used to navigate to a specified web page.
		driver.manage().window().maximize();
		
		// Wait for page title to ensure page loads completely
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		String title = driver.getTitle(); //  title of the current webpage.
		System.out.println("Page Title: " + title);
		
		if(title.equals("OrangeHRM"))
		{
			System.out.println("test passed");
		}
		else {
			System.out.println("test failed");
		}
		WebElement username = driver.findElement(By.name("username")); // find the username textbox
		username.sendKeys("Admin"); //enter value
		WebElement password = driver.findElement(By.name("password")); // find the password textbox
		password.sendKeys("admin123"); // enter value
		WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
		loginButton.click();// click the button
		WebElement forgotPassword = driver.findElement(By.linkText("Forgot your password?"));
		WebElement logo = driver.findElement(By.className("orangehrm-login-branding")); 
		WebElement footerText = driver.findElement(By.className("orangehrm-copyright")); 

	}

}
