import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class First {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().deleteAllCookies();
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		WebElement id = driver.findElement(By.id("inputUsername"));
		id.sendKeys("vsvsd");
		WebElement pw = driver.findElement(By.xpath("//input[@name='inputPassword']"));
		pw.sendKeys("sjsd");
		
		WebElement checkbox1 = driver.findElement(By.id("chkboxOne"));
		System.out.println(checkbox1.isSelected());
		checkbox1.click();
		System.out.println(checkbox1.isSelected());
		
		WebElement checkbox2 = driver.findElement(By.id("chkboxTwo"));
		System.out.println(checkbox2.isSelected());
		checkbox2.click();
		System.out.println(checkbox2.isSelected());
		
		WebElement loginBtn =  driver.findElement(By.cssSelector(".submit.signInBtn"));
		loginBtn.click();
		
		String errortext = driver.findElement(By.cssSelector(".error")).getText();
		System.out.println(errortext);
		
		driver.findElement(By.cssSelector(".forgot-pwd-container a")).click();
			
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Vinayak");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("hsd@dgd.com");
		driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("11234567890");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@class='reset-pwd-btn']")).click();
		
		
		String text2 = driver.findElement(By.cssSelector(".infoMsg")).getText();
		System.out.println(text2);
		
		String[] pwtext = text2.split("'");
		String[] newPwText =pwtext[1].split("'");
		String Password = newPwText[0];
		System.out.println(Password);
		
		
		driver.findElement(By.xpath("//button[@class='go-to-login-btn']")).click();
		Thread.sleep(2000);
		
		id.sendKeys("Vinayak");
		pw.sendKeys(Password);
		loginBtn.click();
		Thread.sleep(2000);
		
		String wltext =  driver.findElement(By.xpath("//p")).getText();
		System.out.println(wltext);
		Assert.assertEquals(wltext, "You are successfully logged in.");
		
		
		driver.findElement(By.xpath("//button[@class='logout-btn']")).click();
		
		
		
		Thread.sleep(5000);
		driver.quit();

	}

}
