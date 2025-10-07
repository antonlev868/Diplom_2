package praktikum.resthandlers.apiclients;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.Assert;

import java.util.Objects;

public class ResponseChecks {

    @Step("Проверка кода ответа")
    public void checkStatusCode(Response response, int code) {
        Allure.addAttachment("Ответ", response.getStatusLine());
        response.then().statusCode(code);
    }

    @Step("Проверка успешности обращения")
    public void checkLabelSuccess(Response response, String expectedValue) {
        Object successRaw = response.then().extract().path("success");
        boolean actual = successRaw instanceof Boolean
                ? (Boolean) successRaw
                : Boolean.parseBoolean(String.valueOf(successRaw));
        boolean expected = Boolean.parseBoolean(expectedValue);
        Assert.assertEquals("Значение поля success не сопадает с ожидаемым", expected, actual);
    }

    @Step("Проверка сообщения ответа")
    public void checkLabelMessage(Response response, String expectedMessage) {
        Object messageRaw = response.then().extract().path("message");
        String actualMessage = messageRaw == null ? null : Objects.toString(messageRaw);
        Assert.assertEquals("Значение поля message не сопадает с ожидаемым", expectedMessage, actualMessage);
    }
}
