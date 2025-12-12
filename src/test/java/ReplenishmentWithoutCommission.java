import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReplenishmentWithoutCommission extends BaseTest{

    private final By COMMUNICATION_SERVICES_LOCATOR = By.xpath("//button[contains(@class, 'select__header')]");
    private final By HOME_INTERNET_LOCATOR = By.xpath("//p[contains(@class, 'select__option') and text()='Домашний интернет']");


    @Test
    public void clickAndWaitLocatorsInReplenishmentForm(){
        CookieTest.cookieButtonElement();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(CookieTest.COOKIE_BUTTON));

        WebElement communicationButton = wait.until(
                ExpectedConditions.elementToBeClickable(COMMUNICATION_SERVICES_LOCATOR)
        );
        communicationButton.click();


        WebElement homeInternetButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(HOME_INTERNET_LOCATOR)
        );
        homeInternetButton.click();

    }
}
