package session03;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class test_PUTMethod {
	@Test
	public void test04()
	{
		//https://reqres.in/api/users/262 
		/*
		 * Here We need to add Dependency " JSON-Simple" to use JSONObject
		 * and import : import org.json.JSONObject;
 		 */
		JSONObject jsonData=new JSONObject();
		jsonData.put("name", "MD");//insert data
		jsonData.put("profile", "SDET");
		
		//2.2nd...in BDD Format
		RestAssured.baseURI="https://reqres.in/api/users/262";
		RestAssured.given().header("Content-type","application/json").
		contentType(ContentType.JSON).
		body(jsonData.toString())
		.when().put()
		.then().statusCode(200)//staus code 200 --for ok
		.log().all();//Logs everything in the response, including e.g. headers, cookies, body. Pretty-prints the body if content-type is either either XML, JSON or HTML..
		
		
	}

}
