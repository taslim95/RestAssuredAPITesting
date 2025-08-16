package session03;

import  org.testng.Assert;
import  org.testng.annotations.Test;
import static io.restassured.RestAssured.*;//to not to use RestAssured Class Name Multiple times to Call method we will be 
//Using Static Key Word before all import Statement
import  io.restassured.response.Response;

/*
 * @author :Taslim
 * GET ___
 *       *1. Response Code 
 *     	 *    2 .Response Body.
 *     	 *     3.Response Time 
 */
public class Test_GetMethod {
	/*
	 *1.... in Normal Format
	 */
	@Test
	public void test01()
	{
		//Response res=RestAssured.get("https://reqres.in/api/users/2"); //and Here WE ARE USING "RestAsssured" Class Multiple times To call
		Response res=get("https://reqres.in/api/users/2");//here we have remove the "RestAssured" class name 
		//by using Static prior to the import Statement
		System.out.println("Response Code : " + res.getStatusCode());//print REsponse Code
		System.out.println("Response Body : " + res.getBody().asString());//print REsponse Body use asString() method to print in String Format
		System.out.println("Response Time: " + res.getTime());//print REsponse Time
		System.out.println("Response Header : " + res.getHeader("Content-Type"));//print REsponse Body-- enter it in KEY VALUE pair
		//validate Status Code
		//Expected Status Code =200
		int expectedStatusCode =200;
		int actualStatusCode=res.getStatusCode();//actual status Code
		Assert.assertEquals(expectedStatusCode, actualStatusCode);//validating Status Code
	}
	/*
	 *2.... in BDD format ..in GIVEN , When , Then Format
	 */
	@Test
	public void test02()
	{//given , when , Then  ---and Here WE ARE USING "RestAsssured" Class Multiple times To call
		//and Here WE ARE USING "RestAsssured" Class Multiple times To call
		//RestAssured.baseURI="https://reqres.in/api/users";//base URI
		//here we have remove the "RestAssured" class name  
		//by using Static prior to the import Statement
		baseURI="https://reqres.in/api/users";//base URI
		//and Here WE ARE USING "RestAsssured" Class Multiple times To call
		//RestAssured.given()
		//here we have remove the "RestAssured" class name 
		//by using Static prior to the import Statement
		given()
		.queryParam("page", "2")//always insert Data in Key And Value Pair
		.when().get()
		.then().statusCode(200);
	}
	
}
