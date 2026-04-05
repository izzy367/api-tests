package api.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class BookStoreGetTest {

    @Test
    public void getAllBooksTest() {
        RestAssured.baseURI = "https://bookstore.toolsqa.com";

        Response response =
                given()
                        .when()
                        .get("/BookStore/v1/Books")
                        .then()
                        .extract().response();

        int statusCode = response.getStatusCode();
        String firstAuthor = response.jsonPath().getString("books[0].author");
        String firstPublisher = response.jsonPath().getString("books[0].publisher");

        // Assertions
        Assert.assertEquals(statusCode, 200);
        Assert.assertEquals(firstAuthor, "Richard E. Silverman");
        Assert.assertEquals(firstPublisher, "O'Reilly Media");

        // Print შედეგები
        System.out.println("Status code: " + statusCode);
        System.out.println("First author: " + firstAuthor);
        System.out.println("First publisher: " + firstPublisher);
    }
}