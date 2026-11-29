package Day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomeWork {

	private static int thread;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//boolean logo=driver.findElement(By.xpath("//h2[@class='title' and text()='Tabs']")).isDisplayed();
		//System.out.println("logo is displayed :"+logo);
		
		//boolean name=driver.findElement(By.id("name")).isEnabled();
		//System.out.println("name box is enabled :"+name);
		
		//WebElement checkbox=driver.findElement(By.id("sunday"));
		//System.out.println("after click ....");
		//checkbox.click();
		//System.out.println(checkbox.isSelected());
		//boolean check1=driver.findElement(By.id("monday")).isSelected();
		//System.out.println("before tick mark"+checkbox);
		//System.out.println("before tick mark"+check1);
		
		

	}

}
