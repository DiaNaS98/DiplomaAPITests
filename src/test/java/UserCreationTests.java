import io.qameta.allure.Description;
import io.restassured.response.Response;
import model.UserModel;
import org.junit.After;
import org.junit.Test;
import steps.UserSteps;

import static data.UserData.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.UserSteps.createUser;

public class UserCreationTests extends BaseAPITest{
   private UserModel user;
   private String token;

   @Test
   @Description("Successful creation of a user")
   public void successfulUserCreationTest() {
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
   @Description("Creation of a user that already exists")
   public void creationOfADuplicatedUserTest() {
       user = new UserModel(EMAIL, PASSWORD, NAME);
       Response createUserResponse = createUser(user)
               .then()
               .log().all()
               .statusCode(200)
               .body("success", equalTo(true))
               .extract().response();

       token = createUserResponse.path("accessToken");

       createUser(user)
               .then()
               .log().all()
               .statusCode(403)
               .body("success", equalTo(false))
               .body("message", equalTo("User already exists"));
   }

   @Test
   @Description("An attempt to create user without required field name")
   public void creationOfUserWithoutNameTest() {
       user = new UserModel(EMAIL, PASSWORD, null);

       createUser(user)
               .then()
               .log().all()
               .statusCode(403)
               .body("success", equalTo(false))
               .body("message", equalTo("Email, password and name are required fields"));
   }

   @Test
   @Description("An attempt to create user without required field password")
   public void creationOfUserWithoutPasswordTest() {
       user = new UserModel(EMAIL, null, NAME);

       createUser(user)
               .then()
               .log().all()
               .statusCode(403)
               .body("success", equalTo(false))
               .body("message", equalTo("Email, password and name are required fields"));
   }

    @Test
    @Description("An attempt to create user without required field email")
    public void creationOfUserWithoutEmailTest() {
        user = new UserModel(null, PASSWORD, NAME);

        createUser(user)
                .then()
                .log().all()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @After
    public void cleanUp() {
       if (token != null) {
           UserSteps.deleteCreatedUser(token);}
       }
}
