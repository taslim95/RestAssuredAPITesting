package session08;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Authorization {
	@Test
	(priority =1)

	public void basicAuth()
	{
		RequestSpecification reqSpec=RestAssured.given();
		//specify URL(URI+EndPoint)
		reqSpec.baseUri("https://postman-echo.com");
		reqSpec.basePath("/basic-auth");
		//Response res=reqSpec.get();
		//Response res=reqSpec.auth().basic("postman", "password").get();//Basic Auth..1. Non Prempitive Auth
		Response res=reqSpec.auth().preemptive().basic("postman", "password").get();//Basic Auth..2.Preemptive Auth

		//print status line
		System.out.println("Response Status : "+res.getStatusLine());//prints Status line
		System.out.println("Response Body : "+res.body().asString());//prints Response Body

	}
	@Test
	(priority =2)
	public void DigestAuth()
	{
		RequestSpecification reqSpec=RestAssured.given();
		//specify URL(URI+EndPoint)
		reqSpec.baseUri("https://httpbin.org");
		reqSpec.basePath("/digest-auth/undefined/taslim/taslim");
		//perform get request
		//Response res=reqSpec.get();

		Response res=reqSpec.auth().digest("taslim", "taslim").get();
		//validation Using Assertion
		Assert.assertEquals(res.statusCode()/*Actual*/, 200/*expected*/,"Check for Status Code");//validate status Code
		//print status line
		System.out.println("Digest Auth Response Status : "+res.getStatusLine());//prints Status line
		System.out.println("Digest Auth Response Body : "+res.body().asString());//prints Response Body

	}
}
