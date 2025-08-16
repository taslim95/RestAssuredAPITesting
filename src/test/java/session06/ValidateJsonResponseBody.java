package session06;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class ValidateJsonResponseBody {
	// URL(BaseURI+EndPoint or BasePath): https://reqres.in/api/users?page=2
	@Test	
	public void UserListResponseBody()
	{
		//1st Step..--create RequestSpecification Object ..i.e an Interface
		RequestSpecification requestSpec=RestAssured.given();
		//2nd Step.. Specify BaseURi
		requestSpec.baseUri("https://reqres.in");
		//3rd Step -- SPecify Base Path
		requestSpec.basePath("/api/users?page=2");	
		//4th Step...Create get Request
		Response res=requestSpec.get();//store this in Response
		//read Response Body
		ResponseBody responseBody= res.getBody();
		String responseString=responseBody.asString();//stores in String Format
		System.out.println("Response Body :  "+responseString);//print Response Body
		//check "George" is present in Response Body Or Not  ---we will use Contains method
		//Assert.assertEquals(responseString.contains("George"),true,"Assertion Error : Gerorge is not in Data");//we are expecting True here
		//NOW -----verify NODE WISE
		/*check "George" is there in First Name or NOt inside NOde--for that we need JsonPath
                Steps-- 1.Copy The Complete JSON Body
                Steps--2.OPen JSON pathFinder Online
                Step3--3.Paste The Complete Path in JSON path finder
                steps--4.select Beutify from Options
                steps--5.Now Copy The Path of George and use it in COde.
		 */
		//create JSON Path OBJECT to use
		//get JSON path View of Response Body
		JsonPath jsonPathView=responseBody.jsonPath();
		//x.data[4].first_name --path //x.data[0]
		String firstName =jsonPathView.get("data[0].first_name");//paste the Path As A parameter
		//NOW validate Using Assert
		Assert.assertEquals(firstName,"George", "Assertion Error :    Check the Name ");//here the expected First Name is "George"
	}

}
