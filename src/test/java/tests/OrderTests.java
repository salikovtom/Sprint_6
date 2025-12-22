package tests;

import data.EntryPoint;
import data.OrderData;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.MainPage;
import pages.OrderPage;
import pages.RentPage;
import utils.BaseTest;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import org.junit.jupiter.params.provider.Arguments;

public class OrderTests extends BaseTest {

    static Stream<Arguments> orderData() {
        OrderData d1 = new OrderData(
                "Иван", "Петров", "Москва, 1", "Тверская", "+79990000001",
                "20.12.2025", "сутки", "Позвоните заранее"
        );

        OrderData d2 = new OrderData(
                "Анна", "Сидорова", "Москва, 2", "Арбатская", "+79990000002",
                "21.12.2025", "двое суток", "Оставьте у двери"
        );

        return Stream.of(
                arguments(EntryPoint.TOP, d1),
                arguments(EntryPoint.BOTTOM, d1),
                arguments(EntryPoint.TOP, d2),
                arguments(EntryPoint.BOTTOM, d2)
        );
    }

    @ParameterizedTest
    @MethodSource("orderData")
    public void shouldCreateOrder(EntryPoint entryPoint, OrderData data) {
        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookies();
        mainPage.clickOrderButton(entryPoint);

        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillForm(data.name, data.surname, data.address, data.metro, data.phone);
        orderPage.clickNext();

        RentPage rentPage = new RentPage(driver);
        rentPage.fillForm(data.date, data.rentPeriod, data.comment);
        rentPage.createOrder();

        // В Chrome может упасть из-за бага — это ок по условию задания
        assertTrue(rentPage.isSuccessModalDisplayed());
    }
}
