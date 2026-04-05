package api.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateUserNegativeTest {

    @Test
    public void createUserWithInvalidPasswordTest() {
        RestAssured.baseURI = "https://bookstore.toolsqa.com";

        String username = "user" + System.currentTimeMillis();

        String requestBody = "{\n" +
                "  \"userName\": \"" + username + "\",\n" +
                "  \"password\": \"test1234\"\n" +
                "}";

        Response response =
                given()
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .post("/Account/v1/User")
                        .then()
                        .extract().response();

        int statusCode = response.getStatusCode();
        String message = response.jsonPath().getString("message");

        Assert.assertEquals(statusCode, 400);
        Assert.assertEquals(message, "Passwords must have at least one non alphanumeric character, one digit ('0'-'9'), one uppercase ('A'-'Z'), one lowercase ('a'-'z'), one special character and Password must be eight characters or longer.");

        System.out.println("Status code: " + statusCode);
        System.out.println("Message: " + message);
    }
}