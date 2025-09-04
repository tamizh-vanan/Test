import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AjaxLoad {
    public static void main(String[] args) {
        WebDriver driver;
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\dtamilvanan\\Downloads\\chromedriver-win64 (7)\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html");
driver.findElement(By.xpath("//button[@id='loadContent']")).click();
        driver.findElement(By.xpath("//div[@id='ajaxContent']"));
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
        WebElement content = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='ajaxContent']")));

        WebElement h2 = content.findElement(By.tagName("//h2"));
        WebElement p = content.findElement(By.tagName("//p"));
        System.out.println("Your text is : "+ h2+" "+p);
    }
}
