package Chaining;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;


public class CreateUser {
@Test
	public void tes_CreateUser(ITestContext context) {
		
		Faker faker=new Faker();
		JSONObject data=new JSONObject();
		data.put("name",faker.name().fullName());
		data.put("gender", "Male");
		data.put("email", faker.internet().safeEmailAddress());
		data.put("status", "Inactive");
		
		String bearerToken="62be4e7e0e40aaa038d5e4ac30a81a87911e3b587552c79a37ae315ced90284f";
		
	int id=	given()
		.headers("Authorization", "Bearer "+bearerToken)
		.contentType("application/json")
		.body(data.toString())
		
		.when()
		.post("https://gorest.co.in/public/v2/users")
		.jsonPath().getInt("id");
	System.out.println("Generated id:" +id);
	
	//context.setAttribute("user_id", id);
	context.getSuite().setAttribute("user_id", id);
		
		
		
	}
	
	
	
	
	

}
