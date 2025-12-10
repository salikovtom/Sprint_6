package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.MainPage;
import utils.BaseTest;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class FaqTests extends BaseTest {

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5,6,7})
    public void answerShouldOpen(int index) {
        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookies();

        mainPage.clickQuestion(index);
        String answer = mainPage.getAnswerText(index);

        assertFalse(answer.isBlank());
    }
}
