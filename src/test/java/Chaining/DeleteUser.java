package Chaining;
import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;
@Test
public class DeleteUser {
	
	public void test_delete(ITestContext context) {
		
		String bearerToken="62be4e7e0e40aaa038d5e4ac30a81a87911e3b587552c79a37ae315ced90284f";
		//int id=(int) context.getAttribute("user_id");
		int id=(int) context.getSuite().getAttribute("user_id");
		
		given()
		   .headers("Authorization","Bearer "+bearerToken)
		  .pathParam("id", id)
		  
		  .when()
		     .delete("https://gorest.co.in/public/v2/users/{id}")
		     
		     .then()
		       .statusCode(204)
		       .log().all();
		   
	}

}
