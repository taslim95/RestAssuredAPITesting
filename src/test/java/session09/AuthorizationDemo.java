package session09;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorizationDemo {
	
	@Test
public void BearerToken()
{//https://gorest.co.in/public/v2/users
		//Create RequestSpecification
	RequestSpecification requestSpec = RestAssured.given();
	requestSpec.baseUri("https://gorest.co.in");
	requestSpec.basePath("/public/v2/users");
	//creating JSON Object
	JSONObject payload =new JSONObject(); 
	//use put method in JSON Object to add Information
	payload.put("name","taslim");//add in KEY -VALUE pair
	payload.put("gender","male");//add in KEY -VALUE pair
	payload.put("email","taslim@abc.com");//add in KEY -VALUE pair
	payload.put("status","Active");//add in KEY -VALUE pair
	//now Add Bearer TOKEN
	String AuthToken= "Bearer 3ac0880919c7d59838b3818705b81bf05d10b961b491b0538b0f9e5b960417ce";
			//After Steps 
			requestSpec.headers("Authorization",AuthToken)
			.contentType(ContentType.JSON)
			.body(payload.toString());
			//to POST the OBJECT --perform Post Request
			Response response=requestSpec.post();
			//validation Using Assertion
			Assert.assertEquals(response.statusCode()/*Actual*/, 201/*expected*/,"Check for Status Code");//validate status Code
			//print status line
			System.out.println(" Response Status Line  : "+response.getStatusLine());//prints Status line
			System.out.println(" Response Body : "+response.body().asString());//prints Response Body

}
}
