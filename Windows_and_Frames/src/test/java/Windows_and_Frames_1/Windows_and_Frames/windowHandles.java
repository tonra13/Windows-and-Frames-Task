package Windows_and_Frames_1.Windows_and_Frames;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class windowHandles {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        

           
            driver.get("https://the-internet.herokuapp.com/windows");
            String originalWindow = driver.getWindowHandle();

            driver.findElement(By.linkText("Click Here")).click();
            wait.until(ExpectedConditions.numberOfWindowsToBe(2));

            Set<String> allWindows = driver.getWindowHandles();

            for (String windowHandle : allWindows) {
                if (!windowHandle.equals(originalWindow)) {
                    driver.switchTo().window(windowHandle);
                    break;
                }
            }

            WebElement heading = driver.findElement(By.tagName("h3"));
            if (heading.getText().equals("New Window")) {
                System.out.println("Text verified: New Window is present.");
            } else {
                System.out.println("Text verification failed.");
            }

            driver.close();
            
            driver.switchTo().window(originalWindow);

            if (driver.getTitle().contains("The Internet")) {
                System.out.println("Original window is active.");
            }
            driver.quit();

        }  
}


