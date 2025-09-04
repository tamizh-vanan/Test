import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class practo {
    @Test
    public void doctor() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\dtamilvanan\\Downloads\\chromedriver-win64 (6)\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver=new ChromeDriver();
        String url="https://www.practo.com/doctors?utm_source=opd_google&utm_medium=156227283291&utm_campaign=20298938780&gad_source=1&gad_campaignid=20298938780&gbraid=0AAAAADgl2cKTrJb-ostJ5TscMpIdeGy7v&gclid=Cj0KCQjwjo7DBhCrARIsACWauSllxQG7FRKxTTXogMILUP5DHB9YZIQZNZnqDlbxgKc7LS5kegiqXfkaAjwnEALw_wcB";
        driver.get(url);
        driver.manage().window().maximize();
        WebElement location = driver.findElement(By.xpath("//input[@placeholder='Search location']"));
        location.clear();
        location.sendKeys("chennai");
       // List<WebElement> dd = driver.findElements(By.xpath("//div[@class='c-omni-suggestion-group']//div/span/div"));

        try {
            WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='c-omni-suggestion-group']//div/span/div")));
            List<WebElement> suggestions = driver.findElements(By.xpath("//div[@class='c-omni-suggestion-group']//div/span/div"));
            for (WebElement suggestion:suggestions) {
                if(suggestion.getText().equalsIgnoreCase("chennai")){
                    suggestion.click();
                    break;
                }
            }

        }catch (StaleElementReferenceException e){
            List<WebElement> suggestions = driver.findElements(By.xpath("//div[@class='c-omni-suggestion-group']//div/span/div"));
            for (WebElement suggestion:suggestions) {
                if(suggestion.getText().equalsIgnoreCase("chennai")){
                    suggestion.click();
                    break;
                }
            }
        }
        WebElement search = driver.findElement(By.xpath("//input[contains(@placeholder, 'Search doctors, clinics, hospitals')]"));
        search.sendKeys("dentist");
        Thread.sleep(500);
        search.sendKeys(Keys.ENTER);
        List<WebElement> doctorcards = driver.findElements(By.xpath("//div[@class='u-border-general--bottom']//div[@class='info-section']"));

        //int maxDoctors = Math.min(10, doctorcards.size());
        for (int i=0; i<=10;i++) {
            WebElement doctorcard=doctorcards.get(i);
            List<WebElement> details = doctorcard.findElements(By.xpath(".//div"));
            Set<String> printedText=new HashSet<>();
            System.out.println("*******************************************************");
            for (WebElement d : details) {
                String text = d.getText().trim();

                if (!text.isEmpty() && printedText.add(text)) {
                    System.out.println(text);

                }

            }
        }
        }
        }



