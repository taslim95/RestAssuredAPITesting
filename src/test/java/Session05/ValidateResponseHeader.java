package Session05;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ValidateResponseHeader {
	// URL(BaseURI+EndPoint or BasePath): https://reqres.in/api/users/2
	@Test
	public void getSingleUser()
	{
		//get Request Specification
		RequestSpecification requestSpec= RestAssured.given();
		//specify BaseUri
		requestSpec.baseUri("https://reqres.in/");
		//specify BasePAth
		requestSpec.basePath("api/users/2");
		//create Get Request
		Response response=requestSpec.get();
		//validate response 
		//String contentType=response.header("Content-Type");//returns String type
		//System.out.println("value Of Content-Type : " + contentType);
		//validate response 
		//String connection=response.header("Connection");//returns String type
		String contentType=response.getHeader("Content-Type");//returns String type

		//System.out.println("value Of Connection : " + connection);
		//read all the response header attributes/keys and print their values
		Headers headersList=response.getHeaders();//returns List OF Headers
		//now iterate using For EACH LOOP
		for (Header header:headersList)//print all the key and value of these
		{
			System.out.println("key :"+ header.getName()/*getting header KEY*/+"value : "+header.getValue()/*getting header value*/);
		}
		//validate header content Type, expected value:application/json; charset=utf-8
		Assert.assertEquals(contentType,"application/json; charset=utf-8","ERROR  :   Content Type not matched");
	}

}
