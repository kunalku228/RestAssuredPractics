package Chaining;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class UpdateUser {
	
	@Test
	public void test_updateUser(ITestContext context) {
		
		Faker faker=new Faker();
		JSONObject data=new JSONObject();
		data.put("name",faker.name().fullName());
		data.put("gender", "Male");
		data.put("email", faker.internet().safeEmailAddress());
		data.put("status", "Active");
		
		String bearerToken="62be4e7e0e40aaa038d5e4ac30a81a87911e3b587552c79a37ae315ced90284f";
	//int id=(int) context.getAttribute("user_id");	
		int id=(int) context.getSuite().getAttribute("user_id");	
		given()
		.headers("Authorization", "Bearer "+bearerToken)
		.contentType("application/json")
		.pathParam("id", id)
		.body(data.toString())
		
		.when()
		.put("https://gorest.co.in/public/v2/users/{id}")
		
		
		.then()
		   .statusCode(200)
		   .log().all();
	
		
	}

}
