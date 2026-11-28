package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.OrderModel;

import static data.OrderData.*;
import static io.restassured.RestAssured.given;

public class OrderSteps {
    @Step("Get list of all ingredients available")
    public static Response getIngredientsList() {
       return given()
               .log().all()
               .get(INGREDIENTS_LIST);
    }

    @Step("Get ingredient one hash")
    public static String getIngredientOneHash() {
        return given()
                .log().all()
                .get(INGREDIENTS_LIST)
                .then()
                .extract().path("data[1]._id");
    }

    @Step("Get ingredient two hash")
    public static String getIngredientTwoHash() {
        return given()
                .log().all()
                .get(INGREDIENTS_LIST)
                .then()
                .extract().path("data[1]._id");
    }

    @Step("Create order")
    public static Response createOrder(OrderModel order, String token) {
        if (token == null) {
            return given()
                    .log().all()
                    .contentType(ContentType.JSON)
                    .body(order)
                    .post(ORDER_CREATION_PATH);
        }
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .header("Authorization", token)
                .body(order)
                .post(ORDER_CREATION_PATH);
    }
}
