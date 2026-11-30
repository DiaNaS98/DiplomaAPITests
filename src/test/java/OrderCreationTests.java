import data.OrderData;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import model.OrderModel;
import model.UserModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.UserSteps;

import java.util.Arrays;
import java.util.List;

import static data.OrderData.*;
import static data.UserData.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.OrderSteps.*;
import static steps.UserSteps.createUser;

public class OrderCreationTests extends BaseAPITest {
    private UserModel user;
    private OrderModel order;
    private String token;

    @Before
    public void creationOfUser() {
        user = new UserModel(EMAIL, PASSWORD, NAME);
        Response createUserResponse = createUser(user)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true))
                .extract().response();
        token = createUserResponse.path("accessToken");
    }

    @Test
    @Description("Successful order creation with authorization and with ingredients")
    public void successfulOrderCreationWithAuthAndIngredientsTest() {
        List<String> ingredients = Arrays.asList(getIngredientOneHash(), getIngredientTwoHash());
        OrderModel order = new OrderModel(ingredients);
        createOrder(order, token)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    @Description("An attempt to create order without authorization")
    public void orderCreationWithoutAuthTest() {
        List<String> ingredients = Arrays.asList(getIngredientOneHash(), getIngredientTwoHash());
        OrderModel order = new OrderModel(ingredients);
        createOrder(order, null)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    @Description("An attempt to create order without ingredients")
    public void orderCreationWithoutIngredientsTest() {
        OrderModel order = new OrderModel(NO_INGREDIENTS_LIST);
        createOrder(order, token)
                .then()
                .log().all()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("message", equalTo("Ingredient ids must be provided"));

    }

    @Test
    @Description("An attempts to create order with invalid hash of ingredients")
    public void orderCreationWithInvalidIngredientHashTest() {
        List <String> ingredient = List.of(WRONG_INGREDIENT_HASH);
        OrderModel order = new OrderModel(ingredient);
        createOrder(order, token)
                .then()
                .log().all()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("message", equalTo("One or more ids provided are incorrect"));
    }

    @After
    public void cleanUp() {
        if (token != null) {
            UserSteps.deleteCreatedUser(token);}
    }
}
