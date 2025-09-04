
import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;
import org.openqa.selenium.*;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.chrome.ChromeDriver;
public class Java {

    public static void main(String[] args) {
        // 1. Read Excel using Fillo
        String xcelpath = "C:\\Users\\dtamilvanan\\Downloads\\page.xlsx";
        List<List<String>> excelData = new ArrayList<>();

        try {
            Fillo fillo = new Fillo();
            Connection connection = fillo.getConnection(xcelpath);
            Recordset recordset = connection.executeQuery("SELECT * FROM Sheet1");

            // Get column names dynamically
            List<String> columnNames = recordset.getFieldNames();
            System.out.println(columnNames);

            while (recordset.next()) {
                List<String> row = new ArrayList<>();
                for (String col : columnNames) {
                    row.add(recordset.getField(col).trim());
                }
                System.out.println(row);
                excelData.add(row);
            }

            recordset.close();
            connection.close();

        } catch (FilloException e) {
            System.err.println("Fillo error: " + e.getMessage());
            return;
        }

        // 2. Start WebDriver and open app
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\dtamilvanan\\Downloads\\chromedriver-win64 (7)\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://testautomationpractice.blogspot.com/");

            WebElement text = driver.findElement(By.xpath("//h2[text()='Pagination Web Table']"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true)", text);

            // 3. Locate all rows in the web table
            List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr"));

            for (WebElement row : rows) {
                List<WebElement> cells = row.findElements(By.tagName("td"));


                int colCountToCompare = cells.size() ;

                // Get all data cells in this row (except status column)
                List<String> webRowData = new ArrayList<>();
                for (int i = 0; i < colCountToCompare; i++) {
                    webRowData.add(cells.get(i).getText().trim());
                }
                System.out.println(webRowData);
                // 4. Check if this web row matches any Excel row
                boolean matched = false;
                for (List<String> excelRow : excelData) {
                    if (excelRow.equals(webRowData)) {
                        matched = true;
                        break;
                    }
                }

                // 5. Click Approve if matched, else print message
                if (matched) {
                    // Click checkbox in this row only (use relative XPath)
                    WebElement checkbox = row.findElement(By.xpath(".//td[4]/input[@type='checkbox']"));
                    checkbox.click();
                    System.out.println("row matched and clicked");
                } else {
                    System.out.println("Row data not matched with Excel.");
                }
            }

        } catch (Exception e) {
            System.err.println("Error during WebDriver execution: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Always quit the driver
            //driver.quit();
        }
    }

}
