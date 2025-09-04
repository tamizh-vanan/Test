import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class fitPeo {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\dtamilvanan\\Downloads\\chromedriver-win64 (5)\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.fitpeo.com/revenue-calculator");
        driver.manage().window().maximize();
       /* WebElement slide = driver.findElement(By.xpath("//span[contains(@class,'MuiSlider-thumb MuiSlider-thumbSizeMedium')]"));

        String css = slide.getCssValue("style");
         String css1 = slide.getAttribute("style");
        System.out.println(css);
        System.out.println(css1);

        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("arguments[0].setAttribute('style' , 'left: 41%;')", slide);
        Thread.sleep(5000);
        css+=slide.getAttribute("style");
        System.out.println(css1);
        driver.findElement(By.xpath("//input[@id=':R57alklbrpida:']")).sendKeys("820");*/



        Thread.sleep(2000);

      /*  // Locate the slider container and thumb
        WebElement slider = driver.findElement(By.cssSelector(".MuiSlider-root"));
        WebElement thumb = driver.findElement(By.cssSelector(".MuiSlider-thumb"));

        // Get slider width
        int sliderWidth = slider.getSize().getWidth();

        // Define the target value as a percentage of the slider width (0-100%)
        double targetPercent = 31.5;  // e.g., move slider to 70%

        // Calculate the offset in pixels from the current thumb position
        double xOffsetd = (sliderWidth * targetPercent) / 100;
        int xOffset = (int) Math.round(xOffsetd) - 1;

        // Create Actions instance
        Actions actions = new Actions(driver);

        // Drag the slider thumb by the calculated offset along X axis
        actions.clickAndHold(thumb).moveByOffset(xOffset , 0).release().perform();*/


        // Get the slider element
        WebElement slider = driver.findElement(By.cssSelector(".MuiSlider-root"));
        WebElement thumb = driver.findElement(By.cssSelector(".MuiSlider-thumb"));
        int sliderStartX = slider.getLocation().getX();          // slider left edge
        int thumbCenterX = thumb.getLocation().getX() + (thumb.getSize().getWidth() / 2); // current thumb center
        System.out.println(thumbCenterX);

        // Desired X position relative to slider start
        int desiredOffsetFromSliderLeft = 820;  // this must be within slider width

        //  Calculate how much to move from current thumb center to target
        int xOffset = desiredOffsetFromSliderLeft - (thumbCenterX - sliderStartX);

        // Drag the thumb
        Actions actions = new Actions(driver);
        actions.clickAndHold(thumb).moveByOffset(xOffset, 0).release().perform();
    }
}
