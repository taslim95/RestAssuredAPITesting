package session04;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.response.ValidatableResponseOptions;
import io.restassured.specification.RequestSpecification;

public class CheckForValidResponseUsingBDDresponse {
	
	 // URL(BaseURI+EndPoint): https://reqres.in/api/users/2
    @Test
    public void getSingleUser_BDDStyle() {
        // 1. BDD Style using Base URI and Validations
       // baseURI = "https://reqres.in";

        given()
            .when()
            .get("https://reqres.in/api/users/2")
            .then()
            .statusCode(200) // Validate status code
            .statusLine("HTTP/1.1 200 OK"); // Validate status line
    }

    @Test
    public void getSingleUser_UsingResponseObject() {
        // 2. Non-BDD Style with Detailed Validation
        baseURI = "https://reqres.in";

        // Step 1: Create Request Specification
        Response response = given().get("/api/users/2");

        // Step 2: Get and Validate Response Code
        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 200, "Incorrect Status Code Received");

        // Step 3: Get and Validate Status Line
        String statusLine = response.getStatusLine();
        Assert.assertEquals(statusLine, "HTTP/1.1 200 OK", "Incorrect Status Line Received");
        
        // Additional: Print the Response (Optional for debugging)
        System.out.println("Response Body: " + response.asString());
    }

    @Test
    public void getSingleUserUsingValidatableResponse() {
        // 3. Using ValidatableResponse for Chained Validations
        baseURI = "https://reqres.in";

        ValidatableResponse validatableResponse = 
            given()
                .when()
                .get("/api/users/2")
                .then()
                .statusCode(200) // Validate status code
                .statusLine("HTTP/1.1 200 OK"); // Validate status line

        // Additional Assertions or Validations (Optional)
        System.out.println("Validations Completed");
    }

}
