package Windows_and_Frames_1.Windows_and_Frames;

import java.util.List;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("http://the-internet.herokuapp.com/nested_frames");


            driver.switchTo().frame("frame-top");

            List<WebElement> frames = driver.findElements(By.cssSelector("frame"));
            System.out.println("Number of frames inside top frame: " + frames.size());

            if (frames.size() == 3) {
                System.out.println("Top frame contains 3 frames");
            }

            driver.switchTo().frame("frame-left");

            String leftText = driver.findElement(By.cssSelector("body")).getText();
            if (leftText.equals("LEFT")) {
                System.out.println("Left frame verified: LEFT");
            }

            driver.switchTo().parentFrame();

            driver.switchTo().frame("frame-middle");

            String middleText = driver.findElement(By.cssSelector("#content")).getText();
            if (middleText.equals("MIDDLE")) {
                System.out.println("Middle frame verified: MIDDLE");
            }


            driver.switchTo().parentFrame();


            driver.switchTo().frame("frame-right");

            String rightText = driver.findElement(By.cssSelector("body")).getText();
            if (rightText.equals("RIGHT")) {
                System.out.println("Right frame verified: RIGHT");
            }


            driver.switchTo().defaultContent();


            driver.switchTo().frame("frame-bottom");

            String bottomText = driver.findElement(By.cssSelector("body")).getText();
            if (bottomText.equals("BOTTOM")) {
                System.out.println("Bottom frame verified: BOTTOM");
            }


            driver.switchTo().defaultContent();
            
            driver.quit();

        } 
            
        
    

	

}
