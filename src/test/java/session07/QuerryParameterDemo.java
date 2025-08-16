package session07;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class QuerryParameterDemo {
	@Test
	public void FilterData() {
//get Request Specification for the given Request
		RequestSpecification requestSpec=RestAssured.given();
		//specify Path --URL-- BASE URI +BASE PATH
		requestSpec.baseUri("https://reqres.in");
		requestSpec.basePath("/api/users");
		//add querry parameter ---for specific User HERE
		requestSpec.queryParam("page",2).queryParam("id", 10);//WE CAN APPEND MULTIPLE qUERRY pARAMETER HERE..
		//perform Get Request
		Response res=requestSpec.get();
		//Read Response Body
		String responseBodyString=res.getBody().asString();
		//print Response Body
		System.out.println("Response Body :   "+responseBodyString);
		//GET jSON pATH VIEW OF rESPONSE bODY	
		JsonPath jsonPathView =res.jsonPath();
		//get First Name
		String firstName=jsonPathView.get("data.first_name");
		//validate the First name-- for Byron
		Assert.assertEquals(firstName, "Byron","Assertion Failed  : Nanme Does not matches");
		
		
		
		
	}
}
