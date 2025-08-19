package demoqa.amazon;

import demoqa.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

public class AmazonTest extends BaseTest {

    @Test
    public void amazonTest(){
        browserManager.open("https://www.amazon.com/");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        WebElement searchInput =driver.findElement(By.id("twotabsearchtextbox"));
        actions.typeWithEnter(searchInput,"iphone");

        List<WebElement> brands=driver.findElements(By.xpath("//ul[@id='filter-p_123']/span/span/li/span/a/span"));
        for (WebElement element :brands){
            actions.click(element);
          System.out.println(actions.getText(element));
       }
   }
}
//домашка прокликать все бренды