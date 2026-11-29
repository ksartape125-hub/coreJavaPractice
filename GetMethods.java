package Day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		
		//get()-- Open the url on the browser
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		// getTitle()- return title of page
		//System.out.print("Title of page : "+driver.getTitle());
		
		//getcurrenturl()- return url of the page
		//System.out.print("current url :"+driver.getCurrentUrl());
		
		//getpagesource()-- Return source code of the page
		//System.out.print("page source :"+ driver.getPageSource());

		//getWindowHandle()-return singlr ID of browser window
		//String windowid= driver.getWindowHandle();
		//System.out.print("window id :"+windowid);
		
		 // driver.findElement(By.linkText("OrangeHRM, Inc")).click();//Open new browser window
		//Set<String> windowid=driver.getWindowHandles();
		//System.out.print(windowid);
		
		// Conditional methods-- Access these commands through web element
		//isdisplayed()
		// isEnabled()
		//isSelected()
		
	}

}
