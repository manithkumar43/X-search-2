
package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void navigateTourl(){
        driver.get("https://www.amazon.in");
    }
    public void getText(List<WebElement> ele, String keyword){
        
        for (WebElement result : ele) {
            String resultText =result.getText();
            if(resultText.toLowerCase().contains(keyword)){
                System.out.println("Laptop text present in product title ");
                break;
                
            }else{
                System.out.println("Laptop text not present in product title ");
            }
            
        }
    }

    public void testCase01(String title) {
        System.out.println("Start Test case: testCase01");
        navigateTourl();
        String ttl =driver.getTitle();
        if(ttl.toLowerCase().contains(title)){
            System.out.println("Totle contains the amazon keyword");
        }else{
            System.out.println("Did not found the expected title");
        }
        


    }
    public void testCase02(){
        navigateTourl();
        WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
        search.click();
        search.sendKeys("laptop");
        search.sendKeys(Keys.ENTER);
        List<WebElement> ele = driver.findElements(By.cssSelector("div[data-cy='title-recipe'] h2 span"));
        this.getText(ele,"Laptop");


    }
    public void testCase03() throws InterruptedException{
        navigateTourl();
        WebElement electronicsNavMenu= driver.findElement(By.partialLinkText("Electronics"));
        electronicsNavMenu.click();
        String Url= driver.getCurrentUrl();
        if (driver.getCurrentUrl().contains("electronic")) {
            System.out.println("Found Electronics text in Url");
        } else {
            System.out.println("Not Found Electronics text in Url");
        }
        

    }
}


