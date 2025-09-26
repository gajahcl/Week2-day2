package Week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.support.ui.Select;

public class createAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions opt=new ChromeOptions();
	
		opt.addArguments("guest");
		
	ChromeDriver driver= new ChromeDriver(opt);
	
	driver.get("http://leaftaps.com/opentaps/control/main");
	driver.manage().window().maximize()	;
	driver.findElement(By.id("username")).sendKeys("DemoCSR");
	driver.findElement(By.id("password")).sendKeys("crmsfa");	
	driver.findElement(By.className("decorativeSubmit")).click();
	driver.findElement(By.linkText( "CRM/SFA")).click();
	driver.findElement(By.linkText("Accounts")).click();
	driver.findElement(By.linkText("Create Account")).click();
	driver.findElement(By.id("accountName")).sendKeys("Gaja");
	driver.findElement(By.name("description")).sendKeys("Selenium Automation Tester");
	//selecting dropdown
	WebElement Computer = driver.findElement(By.name("industryEnumId"));
	Select choose = new Select(Computer);
	choose.selectByVisibleText("Computer Software");
	
	//ownership
	WebElement Options1 = driver.findElement(By.name("ownershipEnumId"));
	Select owner=new Select(Options1);
	owner.selectByVisibleText("S-Corporation");
	
	//sourse
	WebElement Options3 = driver.findElement(By.id("dataSourceId"));
	Select Sourse=new Select(Options3);
	Sourse.selectByValue("LEAD_EMPLOYEE");
	
	//marketing
	WebElement Option3 = driver.findElement(By.id("marketingCampaignId"));
	Select market= new Select(Option3);
	market.selectByIndex(6);
	//State
	
	WebElement Options4 = driver.findElement(By.id("generalStateProvinceGeoId"));
	Select state= new Select(Options4);
	state.selectByValue("TX");
//createaccount
driver.findElement(By.className("smallSubmit")).click();
String title = driver.getTitle();
System.out.println(title);
driver.close();	

		

	}

}
