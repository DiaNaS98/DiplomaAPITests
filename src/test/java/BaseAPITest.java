import io.restassured.RestAssured;
import org.junit.Before;

public class BaseAPITest {
    @Before
    public void setUp() {
        RestAssured.baseURI = "https://stellarburgers.education-services.ru";
    }
}
