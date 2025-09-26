package Week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class CreateleadAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions opt= new  ChromeOptions();
	opt. addArguments("guest");
		
		ChromeDriver driver=new ChromeDriver(opt);
		driver.get("http://leaftaps.com/opentaps/control/main");
		driver.manage().window().maximize()	;
		driver.findElement(By.id("username")).sendKeys("DemoCSR");
		driver.findElement(By.id("password")).sendKeys("crmsfa");	
		driver.findElement(By.className("decorativeSubmit")).click();
		driver.findElement(By.linkText( "CRM/SFA")).click();
		driver.findElement(By.linkText("Leads")).click();
		driver.findElement(By.linkText("Create Lead")).click();
		driver.findElement(By.id("createLeadForm_companyName")).sendKeys("testleaf");
		driver.findElement(By.id("createLeadForm_firstName")).sendKeys("gaja");
		driver.findElement(By.id("createLeadForm_lastName")).sendKeys("v");
		driver.findElement(By.name("submitButton")).click();
       String title = driver.getTitle();
       
		System.out.println(title);
		driver.close();	
		
	 
		    
		
		
		
	
		
		
		

	}

}
