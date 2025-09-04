import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


import java.util.HashMap;
import java.util.Map;

public class DataDriven {
@Test
    public void frame() throws InterruptedException {
    WebDriverManager.chromedriver().setup();
    WebDriver driver=new ChromeDriver();
    /*driver.get("https://demo.automationtesting.in/Frames.html");
    driver.manage().window().maximize();
   driver.switchTo().frame("SingleFrame");
    driver.findElement(By.xpath("(//section/div/div/div/input[@type='text'])[1]")).sendKeys("the");
  driver.switchTo().defaultContent();
    Thread.sleep(3000);
   driver.findElement(By.xpath("//a[@href='#Multiple']")).click();
    Thread.sleep(2000);
   // WebElement iframeElement = driver.findElement(By.xpath("//iframe[contains(@src,'MultipleFrames')]"));
    WebElement multipleTab = driver.findElement(By.xpath("//div[@id='Multiple']"));
    WebElement multipleFrame = multipleTab.findElement(By.tagName("iframe"));



    driver.switchTo().frame(multipleFrame);
    System.out.println("done");
    Thread.sleep(2000);
   // driver.findElement(By.xpath("//input[@xpath='1' and @type='text']")).click();
    WebElement input = driver.findElement(By.xpath("(//div[@class='container']//div[@class='row']//input[@type='text'])"));
    input.sendKeys("Hello from inside the iframe!");*/


    driver.get("https://demo.automationtesting.in/Frames.html");


    driver.findElement(By.xpath("//a[contains(text(),'Iframe with in an Iframe')]")).click();


    WebElement outer = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
    driver.switchTo().frame(outer);

    WebElement inner = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
    driver.switchTo().frame(inner);


    WebElement input_field = driver.findElement(By.xpath("/html/body/section/div/div/div/input"));
    input_field.sendKeys("Typed into nested iframe");





}


    }

