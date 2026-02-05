import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class GreenKart {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		
		String cURL = driver.getCurrentUrl();
		String aURL = "https://rahulshettyacademy.com/seleniumPractise/#/";
		
		
		String[] itemsNeeded = {"Beetroot", "Cauliflower", "Mushroom"};
		Assert.assertEquals(aURL, cURL);
		
		String ctitle = driver.getTitle();
		System.out.println(ctitle);
		Assert.assertEquals(ctitle, "GreenKart - veg and fruits kart");
		
		List<WebElement> productsNames =  driver.findElements(By.cssSelector("h4.product-name"));
		
		for(int i = 0; i<productsNames.size();i++)
			
		{
			String names = productsNames.get(i).getText();
			//System.out.println(names);
			
			String[] name = names.split(" - ");
			String formattedName = name[0];
			//System.out.println(formattedName);
			//arrays to arraylist
			List itemsNeededList = Arrays.asList(itemsNeeded);
			
			if(itemsNeededList.contains(formattedName))
			{
				driver.findElements(By.cssSelector(".product-action button")).get(i).click();
			}
		}
		
			 driver.findElement(By.cssSelector(".cart-icon img")).click();
			 driver.findElement(By.xpath("//div[@class='action-block']/button[text()='PROCEED TO CHECKOUT']")).click();
			
	List<WebElement> cartProducts =  driver.findElements(By.xpath("//p[@class='product-name']"));
	for(int i=0; i<cartProducts.size(); i++)
	{
		String[] cartProduct =  cartProducts.get(i).getText().split(" - ");
		String xyz = cartProduct[0].trim();
		System.out.println(xyz);
	}
	
	driver.findElement(By.cssSelector(".promoCode")).sendKeys("rahulshettyacademy");
	driver.findElement(By.cssSelector(".promoBtn")).click();
	
	//explicit wait usage
	
	WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
	w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoInfo")));
	
	String s = driver.findElement(By.cssSelector(".promoInfo")).getText();
	Assert.assertEquals(s, "Code applied ..!");
	
	String total = driver.findElement(By.cssSelector(".totAmt")).getText();
	int sum =0;
	List<WebElement> tot1 = driver.findElements(By.xpath("//td[5]"));
	for(int i = 1 ; i<tot1.size(); i++ )
	{
		String tot2 = tot1.get(i).getText();
		
		sum = sum + Integer.parseInt(tot2);
		
	}
	//System.out.println(sum);
	
	Assert.assertEquals(sum, Integer.parseInt(total));
	
	
	driver.findElement(By.xpath("//button[text()='Place Order']")).click();
	
	WebElement select =  driver.findElement(By.cssSelector(".products select"));
	Select a = new Select(select);
	a.selectByVisibleText("India");
	
	driver.findElement(By.cssSelector(".chkAgree")).click();
	driver.findElement(By.xpath("//button")).click();
	
	
			
		
		
		Thread.sleep(5000);
		driver.quit();
	}

}
