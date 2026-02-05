import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		//parent to Child
		// Child to parent
		//Sibling
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
		WebElement optiontext2 =  driver.findElement(By.id("checkBoxOption2"));
		System.out.println(optiontext2.isSelected());
		optiontext2.click();
		System.out.println(optiontext2.isSelected());
		String s = driver.findElement(By.xpath("//label[@for='benz']")).getText();
		System.out.println(s);
		
		// Selecting dropdown (Static dropdown)
		WebElement select = driver.findElement(By.id("dropdown-class-example"));
		Select a = new Select(select);
		a.selectByVisibleText(s);
		
		// selecting from dynamic dropdown
		WebElement drpdwn = driver.findElement(By.id("autocomplete"));
		drpdwn.sendKeys("Ind");
		
		List<WebElement> cNames = driver.findElements(By.cssSelector(".ui-menu-item-wrapper"));
		
		for(int i = 0; i<cNames.size();i++)
		{
			if(cNames.get(i).getText().equalsIgnoreCase("India"));
			{
				cNames.get(i).click();
			}
		}
		
		
		
		Thread.sleep(2000);
		driver.quit();

	}

}
