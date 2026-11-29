package Day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		//isDIsplayed()
		//WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		//System.out.println("IsDisplayed :"+logo.isDisplayed());
		
		//isEnabled();-input boxes,dropdown,radio buttom
		//boolean input=driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
		//System.out.println("isEnabled :"+input);
		
		//isSelected- we can use to check element is selected or not.checkboes, radio buttons,sometimes dropdown
		WebElement male=driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female=driver.findElement(By.xpath("//input[@id='gender-female']"));
		System.out.println("bfore selection....");
		System.out.println(male.isSelected());
		System.out.println(female.isSelected());
		
		System.out.println("after selection....");
		male.click();
		System.out.println(male.isSelected());
		System.out.println(female.isSelected());
		
		//Assignment
		//https://testautomationpractice.blogspot.com/
		
		
		

	}

}
