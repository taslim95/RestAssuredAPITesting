package session04;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class CheckForValidResponse {
//URL(BaseURI+EndPoint)--		https://reqres.in/api/users/2 
	@Test
	(enabled=false)
	public void getSingleUser()
	{
		//specify Base URL
		//1st Step...Specify BASE URI
		RestAssured.baseURI= "https://reqres.in/api/users/2";
		//Get Request specification of the request
		//Here RequestSpecification is an Interface .. so,, we can not create Object Of it...
		//Because Interfaces can not have Objects..
		RequestSpecification requestSpec =RestAssured.given();
		//2nd Step-- call get method
		Response response=requestSpec.get();
		
		//3rd Step-- gets response Code
		int statusCode=response.getStatusCode();//return Type int
		//4th Step --  validate Status or Response COde
		Assert.assertEquals(statusCode,200,"InCorrect Status Code Received");//Here Message Will only be Displayed When There is Error
		//to get Status Line--- getStatusLine() returns String
		String statusLine =response.getStatusLine();
		System.out.println(statusLine);
		//validate statusLine ... what we get in Status Line----------protocol ,, status Code,, StringLine
		Assert.assertEquals(statusLine, "HTTP/1.1 200 OK","Incorrect Status Line Received");////Here Message Will only be Displayed When There is Error
			}
	@Test
	public void getSingleUserUsingValidatableResponse()
	{
		//specify Base URL
		//1st Step...Specify BASE URI
		RestAssured.baseURI= "https://reqres.in/api/users/2";
		//Get ValidatableResponse of the request
		             //Here RequestSpecification is an Interface .. so,, we can not create Object Of it...
		              //Because Interfaces can not have Objects..
		RequestSpecification requestSpec =RestAssured.given();
		//2nd Step-- call get method
		Response response=requestSpec.get();
		ValidatableResponse validateRes=response.then();//returns Validatable Response
		//3rd Step --  validate Status COde
		validateRes.statusCode(200);
		System.out.println("Second Validation");
		//status Line
		validateRes.statusLine("HTTP/1.1 200 OK");
		
	}

}
