package session10;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorizationDemo {
//https://api.openweathermap.org/data/2.5/weather?id={city id}&appid={API key} // "id"  and  "appid" ---are the querry param here
	@Test
	public void GetWheatherDataByCity()
	{
		//create RequestSpecification 
		RequestSpecification requestSpec=RestAssured.given();
		requestSpec.baseUri("https://api.openweathermap.org");
		requestSpec.basePath("/data/2.5/weather");
		requestSpec.queryParam("id"/*querry Param*/,"2960" ).queryParam("appid"/*querry Param*/, "1eb0595478c54c06182f8497b66a8cc1"/*API KEY*/);//here ...parameter Name is "id"
		Response response=requestSpec.get();
		//validation Using Assertion
		Assert.assertEquals(response.statusCode()/*Actual*/, 200/*expected*/,"Check for Status Code");//validate status Code
		//print status line and Response Body
		System.out.println(" Response Status Line  : "+response.getStatusLine());//prints Status line
		System.out.println(" Response Body : "+response.body().asString());//prints Response Body

	}
}
