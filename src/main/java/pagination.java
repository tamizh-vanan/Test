import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Locale;

public class pagination {

    @Test
    public void run() {

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\dtamilvanan\\Downloads\\chromedriver-win64 (7)\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

       // System.out.println(name);
        WebElement text = driver.findElement(By.xpath("//h2[text()='Pagination Web Table']"));
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)", text);
        List<WebElement> row = driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr/td[2]"));
        List<WebElement> row1 = driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr"));
        for (WebElement r:row1) {
            System.out.println(r.getText().split(" "));
        }System.out.println("****************************************");
        List<WebElement> cbox = driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr/td[4]/input[@type='checkbox']"));
Actions action=new Actions(driver);
        for (WebElement rows:row) {
            System.out.println( rows.getText());
            for (WebElement cb:cbox) {
                if(!cb.isSelected()){
                    cb.click();
                    break;
                }

            }


        }

            }}




   /* List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']//tr"));

        for (WebElement row : rows) {
                List<WebElement> cells = row.findElements(By.tagName("td"));

        // Ensure we have at least 4 columns
        if (cells.size() >= 4) {
        String name = cells.get(1).getText();  // 2nd <td> is the name
        if (name.toLowerCase().startsWith("s")) {
        WebElement checkbox = cells.get(3).findElement(By.tagName("input"));
        if (checkbox.isDisplayed() && !checkbox.isSelected()) {
        checkbox.click();
        System.out.println("Selected checkbox for: " + name);
        }
        }*/