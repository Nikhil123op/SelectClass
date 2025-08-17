package selectclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui. Select;
import java.util.List;


import java.time.Duration;

import org.openqa.selenium.By;

public class singleselect {

	public static void main(String[] args) throws InterruptedException {
		
         WebDriver driver=new ChromeDriver();	
     	driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		 WebElement daydd= driver.findElement(By.id("day"));
         Select daySelect= new Select(daydd);
         daySelect.selectByIndex(21);
         
         WebElement Monthdd= driver.findElement(By.id("month"));
         Select MonthSelect= new Select(Monthdd);
         MonthSelect.selectByIndex(3);
         List<WebElement> options=MonthSelect.getOptions();
         System.out.println(options.get(3).getText());
         for(WebElement i:options)
         {  String text= i.getText();
         System.out.println(text);
         }
         
         
         WebElement Yeardd= driver.findElement(By.id("year"));
         Select YearSelect=new Select(Yeardd);
         YearSelect.selectByValue("2024");
         
         List<WebElement> options2=YearSelect.getOptions();
         System.out.println(options2.get(3).getText());
         for(WebElement i:options2)
         {  String text= i.getText();
         System.out.println(text);
         }
         
         Thread.sleep(4000);
         driver.quit();
         
         

	}

}
