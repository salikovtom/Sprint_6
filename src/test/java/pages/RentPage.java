package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class RentPage {

    private final WebDriver driver;

    private final By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By rentDropdown = By.className("Dropdown-control");
    private final By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");

    private final By orderButton = By.xpath("//div[contains(@class,'Order_Buttons')]/button[text()='Заказать']");
    private final By yesButton = By.xpath("//button[text()='Да']");

    private final By modal = By.xpath("//div[contains(@class,'Order_Modal') or contains(@class,'Modal')]");

    public RentPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillForm(String date, String rentPeriod, String comment) {
        driver.findElement(dateField).sendKeys(date);
        driver.findElement(dateField).sendKeys(Keys.ENTER);

        driver.findElement(rentDropdown).click();
        driver.findElement(By.xpath("//div[@class='Dropdown-option' and text()='" + rentPeriod + "']")).click();

        driver.findElement(commentField).sendKeys(comment);
    }

    public void createOrder() {
        driver.findElement(orderButton).click();
        driver.findElement(yesButton).click();
    }

    public boolean isSuccessModalDisplayed() {
        return driver.findElement(modal).getText().contains("Заказ оформлен");
    }
}
