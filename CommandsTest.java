import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommandsTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        WebElement button = driver.findElement(By.xpath("//*[@id='input-example']/button"));
        button.click();

        try {
            WebElement message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"message\"]"))
            );
            System.out.println("Message visible: " + message.getText());
        } catch (TimeoutException e) {
            System.out.println("Message did not appear within 15 seconds.");
        }

        try {
            if (wait.until(ExpectedConditions.textToBe(By.xpath("//*[@id='input-example']/button"), "Disable"))) {
                System.out.println("Button is now disabled.");
            }
        } catch (TimeoutException e) {
            System.out.println("Button text did not become 'Disable' in time.");

        }

        WebElement input = driver.findElement(By.xpath("//*[@id=\"input-example\"]/input"));

        input.sendKeys("Bootcamp");
        input.clear();

        driver.navigate().to("http://the-internet.herokuapp.com/drag_and_drop");

        WebElement blockA = driver.findElement(By.xpath("//*[@id=\"column-a\"]"));
        WebElement blockB = driver.findElement(By.xpath("//*[@id=\"column-b\"]"));

        if(blockA.getLocation().getY() == blockB.getLocation().getY())
                System.out.println("სვეტები A და B წარმატებით არიან გასწორებული");

        driver.quit();
    }
}
