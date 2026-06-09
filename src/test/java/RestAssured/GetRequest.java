package RestAssured;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class GetRequest {
	
	
@Test

void listUser() {
	
	given()
	
	.when().get("https://fakeapi.net/users")
	.then().statusCode(200)
	.body("pagination.page", equalTo(1))
    .body("pagination.limit", equalTo(10))
    
    // 3. Verifying specific data objects using index (0-based)
    .body("data[0].email", equalTo("john@example.com"))
    .body("data[0].name.firstname", equalTo("John"))
    
    // 4. Verifying an array inside an object
    .body("data[0].orders", hasItems(1, 2))
    
    // 5. Advanced: Finding a specific user by username and validating their city
    .body("data.find { it.username == 'janedoe' }.address.city", equalTo("New York"))
    
    // Log everything to the console
    .log().all();
	
}
	
	
	

}
