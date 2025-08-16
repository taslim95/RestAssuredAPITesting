package session03;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Test_PostMethod {
	@Test
	public void test03()//1st ..create JSON DATA
	{
		/*
		 * Here We need to add Dependency " JSON-Simple" to use JSONObject
		 * and import : import org.json.JSONObject;
 		 */
		JSONObject jsonData=new JSONObject();
		jsonData.put("name", "Taslim");//insert data
		jsonData.put("profile", "QA");
		
		//2.2nd...in BDD Format
		RestAssured.baseURI="https://reqres.in/api/users";
		RestAssured.given().header("Content-type","application/json").
		contentType(ContentType.JSON).
		body(jsonData.toString())
		.when().post()
		.then().statusCode(201)//staus code 201 --for successful creatio
		.log().all();//Logs everything in the response, including e.g. headers, cookies, body. Pretty-prints the body if content-type is either either XML, JSON or HTML..
		
	}
	
	//https://reqres.in/api/users/262 

}
