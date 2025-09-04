import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.Set;

public class Ajax {

    public static void main(String[] args) throws MalformedURLException {
         WebDriver driver;
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\dtamilvanan\\Downloads\\chromedriver-win64 (7)\\chromedriver-win64\\chromedriver.exe");
         driver = new ChromeDriver();
        /*DesiredCapabilities caps = new DesiredCapabilities();
        caps.setBrowserName("chrome");
        driver = new RemoteWebDriver(new URL("http://192.168.2.102:4444"), caps);*/
        driver.get("https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html");
        System.out.println(driver.getTitle());
        driver.manage().window().maximize();
        WebElement popup=driver.findElement(By.xpath("//button[@id='PopUp']"));
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)",popup);
        popup.click();
        Set<String> windows = driver.getWindowHandles();
        Iterator<String> s = windows.iterator();
while(s.hasNext()){
    String windowId = s.next();
    System.out.println(driver.getTitle()+ windowId);
    String childWindow = s.next();
    System.out.println(driver.getTitle()+childWindow);
    driver.switchTo().window(childWindow);
    try {

        driver.manage().window().maximize();
        driver.findElement(By.xpath("//div[@class='buttons_pzbO']//a[@class='getStarted_Sjon']")).click();
    }catch(Exception e){
        System.out.println(e);
    }
}




        }
    }

