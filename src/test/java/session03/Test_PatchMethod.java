package session03;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Test_PatchMethod {
	@Test
	public void test05()
	{
		//https://reqres.in/api/users/262 
		/*
		 * Here We need to add Dependency " JSON-Simple" to use JSONObject
		 * and import : import org.json.JSONObject;
 		 */
		JSONObject jsonData=new JSONObject();
		jsonData.put("name", "AKhtar");//insert data 
		jsonData.put("profile", "QA");//insert data
		
		//2.2nd...in BDD Format
		RestAssured.baseURI="https://reqres.in/api/users/262";
		RestAssured.given().header("Content-type","application/json").
		contentType(ContentType.JSON).
		body(jsonData.toString())
		.when().patch()//patch For PARtial Update
		.then().statusCode(200)//staus code 200 --for successful creation
		.log().all();//Logs everything in the response, including e.g. headers, cookies, body. Pretty-prints the body if content-type is either either XML, JSON or HTML..
		
		
	}


}
