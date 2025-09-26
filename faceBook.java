package Week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class faceBook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions opt=new ChromeOptions();
         opt.addArguments("guest");
		
		
		ChromeDriver driver =new ChromeDriver();
		
		driver.get("https://en-gb.facebook.com/");
		driver.manage().window().maximize();
		
		
		WebElement account = driver.findElement(By.linkText("Create new account"));
		
		account.click();
		driver.findElement(By.name("firstname")).sendKeys("Gaja");
		driver.findElement(By.name("lastname")).sendKeys("V");
		WebElement dropDownElement1 = driver.findElement(By.id("day"));
		Select options= new Select(dropDownElement1);
		options.selectByValue("7");
		
		WebElement dropDownElement2 = driver.findElement(By.id("month"));
		
		Select options2 =new Select(dropDownElement2);
		options2.selectByVisibleText("Jul");
		
		WebElement dropDownElement3 = driver.findElement(By.id("year"));
		Select options3 =new Select(dropDownElement3);
		options3.selectByValue("1979");
		
		driver.findElement(By.xpath("//input[@name='sex' and  @value ='2']")).click();
           String title = driver.getTitle();
		
		
		
		System.out.println(title);
		
		
		
				
		
		
	
		
				
				
		

		
		
		
	}
		
		

}
