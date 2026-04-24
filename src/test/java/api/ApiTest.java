package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiTest {

    private static final Logger logger = LoggerFactory.getLogger(ApiTest.class);

    @Test
    public void getUsersTest() {
        logger.info("Starting API Test: Fetching users from https://jsonplaceholder.typicode.com/users/2");

        Response response = RestAssured
                .given()
                .log().all() // RestAssured native logging
                .when()
                .get("https://jsonplaceholder.typicode.com/users/2");

        logger.info("Received Response. Status Code: {}", response.getStatusCode());
        logger.info("Response Body: \n{}", response.getBody().asPrettyString());

        // Extracting name from JSON instead of strictly checking 401 code
        String name = response.jsonPath().getString("name");
        
        Assert.assertEquals(name, "Ervin Howell");
        logger.info("API Test Validation Passed! Successfully asserted user name is: {}", name);
    }
}