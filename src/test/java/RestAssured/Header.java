package RestAssured;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import io.restassured.http.Headers;

import org.testng.annotations.Test;


import io.restassured.response.Response;
public class Header {
	
	@Test
	void getHearder() {
		
		Response res=given()
		.when().get("https://www.google.com/");
			
			Headers myHeaders=res.getHeaders();
			
			for(io.restassured.http.Header hd: myHeaders) {
				System.out.println(hd.getName() + " ========> " + hd.getValue());
				
			}
	}

}
