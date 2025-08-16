package session03;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Test_DeleteMethod {
	@Test
	public void test06()
	{
		//https://reqres.in/api/users/262 
					
		//2.2nd...in BDD Format
		RestAssured.baseURI="https://reqres.in/api/users/262";
		RestAssured.given()
		.when().delete()// For delete
		.then().statusCode(204)//staus code 204 --for delete
		.log().all();//Logs everything in the response, including e.g. headers, cookies, body. Pretty-prints the body if content-type is either either XML, JSON or HTML..
		
		
	}



}
