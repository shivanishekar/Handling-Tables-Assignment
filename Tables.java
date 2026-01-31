// Navigate to https://practice.expandtesting.com/dynamic-table and read the web table and print values

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicTableHandling {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://practice.expandtesting.com/dynamic-table");

        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

        for (int i = 1; i <= rows.size(); i++) {

            List<WebElement> columns = driver.findElements(
                    By.xpath("//table/tbody/tr[" + i + "]/td"));

            for (WebElement cell : columns) {
                System.out.print(cell.getText() + "   ");
            }
            System.out.println();
        }
        driver.quit();
    }
}
