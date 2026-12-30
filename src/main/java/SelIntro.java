import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SelIntro {
    public static void main(String[] args) {
            System.setProperty("webdriver.edge.driver", "C:\\Users\\jeevan\\IdeaProjects\\Selenium_Java_Practise\\src\\test\\resources\\drivers\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        driver.get("https://courses.rahulshettyacademy.com/sign_up");
        driver.manage().window().maximize();
        driver.findElement(By.ById.id("name")).sendKeys("Renu");
        driver.findElement(By.ById.id("email")).sendKeys("renu.jeevan@gmail.com");
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
        driver.findElement(By.ByXPath.xpath(("//div[contains(text(),'I agree to receive promotional and instructional e')]"))).click();
        driver.findElement(By.ByXPath.xpath("//span[normalize-space()='Send code']")).click();
        //test data for Git understanding
        //test data 1 for Git understanding
        //test data  for Git understanding

    }

    private static void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
