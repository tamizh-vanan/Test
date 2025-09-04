import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.time.Duration;
import java.util.*;
import java.util.regex.*;
import java.text.SimpleDateFormat;

public class GetData {

    private static final String EXCEL_PATH = "C:\\Users\\dtamilvanan\\IdeaProjects\\CucumberFramework\\CucumberFramework\\DataDrivenData.xlsx";

    public static String replacePlaceholders(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        Pattern pattern = Pattern.compile("&(\\w+)&");
        Matcher matcher = pattern.matcher(input);

        StringBuffer result = new StringBuffer();

        while (matcher.find()) {
            String key = matcher.group(1); // e.g., Username, RandomEmail, etc.
            String value;

            // Check for dynamic value
            if (isDynamicKey(key)) {
                value = generateDynamicValue(key);
            } else {
                // Static Excel value
                value = fetchValueFromExcel(key);
            }

            matcher.appendReplacement(result, value != null ? Matcher.quoteReplacement(value) : "");
        }

        matcher.appendTail(result);
        return result.toString();
    }

    // Handle known dynamic keys
    private static boolean isDynamicKey(String key) {
        return key.startsWith("Random") || key.equalsIgnoreCase("UUID") || key.equalsIgnoreCase("CurrentDate");
    }

    private static String generateDynamicValue(String key) {
        Random random = new Random();

        switch (key) {
            case "RandomNumber":
                return String.valueOf(100000 + random.nextInt(900000));

            case "RandomName":
                return "User" + random.nextInt(10000);

            case "RandomEmail":
                return "user" + random.nextInt(10000) + "@example.com";

            case "RandomPhone":
                return "9" + (100000000 + random.nextInt(899999999)); // Starts with 9, 10-digit

            case "UUID":
                return UUID.randomUUID().toString();

            case "CurrentDate":
                return new SimpleDateFormat("yyyy-MM-dd").format(new Date());

            case "CurrentTimestamp":
                return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

            default:
                return "UNKNOWN_DYNAMIC_KEY";
        }
    }

    // Fetch from Excel using Fillo
    private static String fetchValueFromExcel(String key) {
        try {
            Fillo fillo = new Fillo();
            Connection connection = fillo.getConnection(EXCEL_PATH);
            String query = "Select * from Sheet1 WHERE Key='" + key + "'";
            Recordset rs = connection.executeQuery(query);

            String value = null;
            if (rs.next()) {
                value = rs.getField("Value");
            }

            rs.close();
            connection.close();
            return value;
        } catch (Exception e) {
            System.err.println("Excel fetch failed for key: " + key);
            e.printStackTrace();
            return null;
        }
    }


    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.get("https://sbx-doctorweb.managemyhealth.in:900/authentication/mmh/login");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for the input field to be visible using stable XPath
        WebElement UN = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@placeholder='Enter registered mobile number']")
        ));
       // WebElement UN = driver.findElement(By.xpath("//input[@class='p-inputtext p-component p-element ng-pristine ng-valid ng-touched']"));
       Thread.sleep(2000);
        String uu = GetData.replacePlaceholders("&RandomNumber&");
        System.out.println("Your username is "+uu);

        /*GetData.data("Password");*/
        System.out.println("Displayed:  "+UN.isDisplayed());
        System.out.println("Enabled:  "+UN.isEnabled());
        StringSelection selection = new StringSelection(uu);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
        System.out.println("content pasted");
UN.sendKeys(Keys.CONTROL,"v");

    }
}
