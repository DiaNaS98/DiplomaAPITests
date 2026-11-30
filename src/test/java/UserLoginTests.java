import io.qameta.allure.Description;
import io.restassured.response.Response;
import model.UserModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.UserSteps;

import static data.UserData.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.UserSteps.createUser;
import static steps.UserSteps.logInUser;

public class UserLoginTests extends BaseAPITest {
    private UserModel user;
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
    @Description("Successful user log in")
    public void successfulUserLOginTest() {
        Response loginUserResponse = logInUser(user)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true))
                .extract().response();
        String token = loginUserResponse.path("accessToken");
    }

    @Test
    @Description("An attempt to log in user with wrong email")
    public void userLogInWithWrongEmailTest() {
        UserModel userWithWrongEmail = new UserModel("wrongEmail", PASSWORD);
        logInUser(userWithWrongEmail)
                .then()
                .log().all()
                .statusCode(401)
                .body("message", equalTo("email or password are incorrect"));
    }

    @Test
    @Description("An attempt to log in user with wrong password")
    public void userLogInWithWrongPasswordTest() {
        UserModel userWithWrongPassword = new UserModel(EMAIL,"wrongPassword");
        logInUser(userWithWrongPassword)
                .then()
                .log().all()
                .statusCode(401)
                .body("message", equalTo("email or password are incorrect"));
    }

    @After
    public void cleanUp() {
        if (token != null) {
            UserSteps.deleteCreatedUser(token);}
    }

}
