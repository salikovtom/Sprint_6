package pages;

import data.EntryPoint;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;

    // Кнопка "Заказать" сверху
    private final By topOrderButton =
            By.xpath("//div[contains(@class,'Header')]/button[text()='Заказать']");

    // Кнопка "Заказать" снизу
    private final By bottomOrderButton =
            By.xpath("//div[contains(@class,'Home_FinishButton')]/button[text()='Заказать']");

    // Кнопка принятия cookies
    private final By cookieButton = By.id("rcc-confirm-button");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Принять cookies (безопасно)
    public void acceptCookies() {
        if (driver.findElements(cookieButton).isEmpty()) {
            return;
        }

        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(cookieButton));
            driver.findElement(cookieButton).click();
        } catch (Exception e) {
            // если обычный клик не сработал — кликаем через JS
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();",
                    driver.findElement(cookieButton)
            );
        }
    }

    // Клик по кнопке заказа (2 точки входа)
    public void clickOrderButton(EntryPoint point) {
        By button = point == EntryPoint.TOP ? topOrderButton : bottomOrderButton;
        scrollTo(button);
        driver.findElement(button).click();
    }

    // ===== FAQ =====
    public By questionByIndex(int index) {
        return By.id("accordion__heading-" + index);
    }

    public By answerByIndex(int index) {
        return By.id("accordion__panel-" + index);
    }

    public void clickQuestion(int index) {
        By question = questionByIndex(index);
        scrollTo(question);
        driver.findElement(question).click();
    }

    public String getQuestionText(int index) {
        return driver.findElement(questionByIndex(index)).getText();
    }

    public String getAnswerText(int index) {
        return driver.findElement(answerByIndex(index)).getText();
    }

    private void scrollTo(By locator) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                driver.findElement(locator)
        );
    }
}
