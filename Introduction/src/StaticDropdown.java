import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class StaticDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		WebElement drpdwn =  driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select a = new Select(drpdwn);
		a.selectByVisibleText("USD");
		System.out.println(a.getFirstSelectedOption().getText());
		a.selectByValue("INR");
		System.out.println(a.getFirstSelectedOption().getText());
		a.selectByContainsVisibleText("AED");
		System.out.println(a.getFirstSelectedOption().getText());
		
		//Auto suggestive Dropdown
		
//		driver.findElement(By.id("autosuggest")).sendKeys("Ind");
//		Thread.sleep(3000);
//				
//		List<WebElement> options = driver.findElements(By.xpath("//li[@class='ui-menu-item']/a"));
//				
//		for(WebElement option : options) 
//		{
//			if(option.getText().equalsIgnoreCase("India"));
//			{
//				option.click();
//				break;
//			}
//					
//		}
//		
		driver.findElement(By.id("autosuggest")).sendKeys("ind");
		Thread.sleep(3000);

		List<WebElement> options =driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		for(WebElement option :options)
		{
			if(option.getText().equalsIgnoreCase("India"))
			{
				option.click();
				break;
			}

		}
		// Selecting adults and kids
		
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		
		for (int i=1; i<5; i++)
		{
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		driver.findElement(By.cssSelector(".buttonN")).click();
		
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
		// dynamic dropdwon (From)
		
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_originStation1_CTNR'] //a[@value='PNQ']")).click();
		Thread.sleep(2000);
		//To
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='BLR']")).click();
		
		
		// Selecting date
		
		driver.findElement(By.xpath("//a[@class='ui-state-default ui-state-active']")).click();
		
		
		Thread.sleep(2000);
		driver.quit();
		
	}

}
