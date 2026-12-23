package vvce.com.abc;






import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class IonCudos {
    public static void main(String[] args) throws Exception {
        WebDriver d = new ChromeDriver();

        d.manage().window().maximize();
        d.get("https://vvce.ion-education.in/login");

        d.findElement(By.id("username")).sendKeys("sujan21012007@gmail.com");
        d.findElement(By.id("password")).sendKeys("password");
        d.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(1500000);

        String actualTitle = d.getTitle();
        boolean isPass = actualTitle.equals("IONERP");

        System.out.println("RESULT: " + (isPass ? "PASS" : "FAIL")
                + " (Actual Title: " + actualTitle + ")");

        d.quit();
    }
}
