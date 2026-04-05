package api.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateUserTest {

    @Test
    public void createUserTest() {
        RestAssured.baseURI = "https://bookstore.toolsqa.com";

        // დინამიური username (ყოველ ჯერზე უნიკალური)
        String username = "user" + System.currentTimeMillis();

        String requestBody = "{\n" +
                "  \"userName\": \"" + username + "\",\n" +
                "  \"password\": \"Test1234!\"\n" +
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
        String responseUsername = response.jsonPath().getString("username");
        String userID = response.jsonPath().getString("userID");

        // Assertions
        Assert.assertEquals(statusCode, 201);
        Assert.assertEquals(responseUsername, username);
        Assert.assertNotNull(userID);

        // Print
        System.out.println("Status code: " + statusCode);
        System.out.println("Username: " + responseUsername);
        System.out.println("User ID: " + userID);
    }
}