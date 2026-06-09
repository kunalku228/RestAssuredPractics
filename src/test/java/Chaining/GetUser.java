package Chaining;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.ITestContext;
import org.testng.annotations.Test;
public class GetUser {
	
	@Test
	public void test_getUser(ITestContext context) {
		
		//int id= (int) context.getAttribute("user_id");
		
		int id=(int) context.getSuite().getAttribute("user_id");
		String bearerToken="62be4e7e0e40aaa038d5e4ac30a81a87911e3b587552c79a37ae315ced90284f";
		
		given()
		   .headers("Authorization","Bearer "+bearerToken)
		   .pathParam("id", id)
		   .when()
		   .get("https://gorest.co.in/public/v2/users/{id}")
		   .then()
		   .statusCode(200)
		   .log().all();
	}

}
