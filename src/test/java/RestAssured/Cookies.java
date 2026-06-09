package RestAssured;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Cookies {
	
	@Test
	
	void getCookies() {
		
		Response res=given()
		
		.when().get("https://www.google.com/");
		
		//String cookies_value=res.getCookie("ACE");
		
		//System.out.println("cookies Value"  +cookies_value);
		
		Map<String,String>cookies_value=res.getCookies();
		System.out.println(cookies_value.keySet());
		
		for(String k: cookies_value.keySet()) {
			String cookies_Value=res.getCookie(k);
			System.out.println(k+"       "+cookies_Value);
			
		}
		
	}

}
