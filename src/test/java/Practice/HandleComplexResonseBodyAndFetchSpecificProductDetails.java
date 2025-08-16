package Practice;

import static io.restassured.RestAssured.get;


import java.util.List;

import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class HandleComplexResonseBodyAndFetchSpecificProductDetails
{

    @Test
    public void TestGetMethod() {
        // Send GET request
        Response res = get("https://automationexercise.com/api/productsList");
        List<Integer> ids = JsonPath.read(res.asString(), "products[*]");
        System.out.println("All Product IDs: " + ids);


  
        List<Integer> blueTopId = JsonPath.read(res.asString(),"products[?(@.name == 'Men Tshirt')].id");
        System.out.println("Blue Top ID: " + blueTopId);
    }
}
/*Code Explanation
1️⃣ Package and Imports
package Practice;

import static io.restassured.RestAssured.get;   // Allows calling get() without RestAssured.get()

import java.util.List;
import org.testng.annotations.Test;
import com.jayway.jsonpath.JsonPath;
import io.restassured.response.Response;


package Practice; → This is the folder (package) your class belongs to.

import static io.restassured.RestAssured.get; → Lets you call get() directly without typing RestAssured.get().

import com.jayway.jsonpath.JsonPath; → This is Jayway JsonPath, a library that helps extract specific data from JSON using path expressions.

import io.restassured.response.Response; → Represents the HTTP response we get from the API.

import org.testng.annotations.Test; → This allows you to mark the method as a TestNG test.

2️⃣ Class Declaration
public class HandleComplexResonseBodyAndFetchSpecificProductDetails


This is your Java class — the program’s container.

3️⃣ Test Method
@Test
public void TestGetMethod() {


@Test → Tells TestNG that this is a test method.

TestGetMethod() → The function name where API testing logic is written.

4️⃣ Sending GET Request
Response res = get("https://automationexercise.com/api/productsList");


This sends a GET request to the API endpoint https://automationexercise.com/api/productsList.

Response res → Stores the API response.

Example: If you open this URL in a browser or Postman, you’ll see a JSON list of products.

5️⃣ Extracting All Products
List<Integer> ids = JsonPath.read(res.asString(), "products[*]");
System.out.println("All Product IDs: " + ids);


res.asString() → Converts the API response to a String.

"products[*]" → JsonPath syntax meaning:

"products" → Go inside the products array in the JSON.

"[*]" → Select all elements from that array.

List<Integer> ids → Stores the extracted product data (but here your code is trying to store the entire product objects as integers — ideally, you should extract "products[*].id" if you only want IDs).

6️⃣ Filtering for a Specific Product
List<Integer> blueTopId = JsonPath.read(res.asString(),"products[?(@.name == 'Men Tshirt')].id");
System.out.println("Blue Top ID: " + blueTopId);


"products[?(@.name == 'Men Tshirt')].id" → JsonPath filter meaning:

"products" → Go inside the products array.

[?(@.name == 'Men Tshirt')] → Filter only those objects where name equals "Men Tshirt".

.id → From that filtered object, get the id value.

This returns a list of IDs for all "Men Tshirt" products.

Flow in Simple Words

Send a GET request to fetch all products from the API.

Get all products (currently it’s pulling everything, but ideally just IDs).

Search for "Men Tshirt" in the list and get its ID.

Print both results in the console.

Example Output
All Product IDs: [{id=1, name=Blue Top, category=...}, {...}]
Blue Top ID: [3]


💡 Fix Suggestion for Beginner-Friendly Output
If you only want all IDs, change:

List<Integer> ids = JsonPath.read(res.asString(), "products[*].id");


This way, ids will be a clean list of integers.*/
