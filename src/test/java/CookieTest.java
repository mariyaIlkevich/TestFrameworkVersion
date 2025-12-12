import groovy.util.logging.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

@Slf4j
public class CookieTest extends BaseTest {

    private final By COOKIE_BUTTON = By.id("cookie-agree");

    @Test
    public void cookieButtonElement() {

        List<WebElement> cookieButtons = driver.findElements(COOKIE_BUTTON);

        if (cookieButtons.isEmpty()) {
//            log.info("Баннер с куки не найден. Пропускаем клик.");
            return;
        }

        WebElement cookieButton = cookieButtons.getFirst();

//        log.info("Баннер с куки найден. Кликаем.");
        Assertions.assertTrue(cookieButton.isDisplayed(), "Кнопка 'Согласен с cookie' должна быть видна.");
        cookieButton.click();
    }
}
