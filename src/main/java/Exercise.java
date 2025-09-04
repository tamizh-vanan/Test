import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

public class Exercise {
    public static void main(String[] args) throws IOException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\dtamilvanan\\Downloads\\chromedriver-win64 (7)\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html");
        driver.manage().window().maximize();
        WebElement BrokenLink=driver.findElement(By.xpath("//div[@id='broken-links']"));
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)",BrokenLink);
        List<WebElement> links=driver.findElements(By.xpath("//div[@id='broken-links']//a"));
        for (WebElement link:links) {
             String url = link.getAttribute("href");
            HttpURLConnection conn=(HttpURLConnection) (new URL(url).openConnection());
conn.setRequestMethod("HEAD");
conn.connect();
            int resp = conn.getResponseCode();
            if(resp>=400){
                System.out.println("Code is broken"+ resp);
            }else System.out.println("not broken");
        }

    }
}
