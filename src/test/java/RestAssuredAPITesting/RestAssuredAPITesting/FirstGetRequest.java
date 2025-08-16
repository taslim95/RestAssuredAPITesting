package RestAssuredAPITesting.RestAssuredAPITesting;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class FirstGetRequest {
//https://reqres.in/
	@Test	
	void TestCase01()
	{
	Response res=RestAssured.get("https://reqres.in/api/users/2");// URI+Endpoint
	System.out.println(res.asString());//here we have used .asString method to print those ResponseCode in StringFormat
	System.out.println("STATUS CODE :- "+res.getStatusCode());
	}
}
 