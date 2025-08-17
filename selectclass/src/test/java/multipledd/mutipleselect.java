package multipledd;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui. Select;
import java.util.List;


import java.time.Duration;

import org.openqa.selenium.By;

public class mutipleselect {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 
		driver.get("file:///C:/Users/nikhi/Selenium_2/selectclass/src/test/java/multipledd/mutipledd.html");
		WebElement cardd= driver.findElement(By.id("cars"));
		Select secar= new Select(cardd);
		secar.selectByIndex(3);
		secar.selectByIndex(1);
		secar.selectByValue("opel");
		secar.selectByVisibleText("Volvo");
		 
		Thread.sleep(3000);
		secar.deselectByIndex(3);
		secar.deselectByVisibleText("Volvo");
		secar.deselectByValue("opel");
		  
		  List<WebElement> options=secar.getOptions();
	         System.out.println(options.get(2).getText());
	         for(WebElement i:options)
	         {  String text= i.getText();
	         System.out.println(text); 
	         }
		
		Thread.sleep(4000);
		secar.deselectAll();
		driver.quit();
		

	}

}
