package com.endpoints;

import org.apache.logging.log4j.core.appender.routing.Routes;

import com.payloadPOJO.Contact;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class ContactEndpoints {
	
	   public static Response addContact(String token, Contact contact) {

	        return given()
	                .auth().oauth2(token)
	                .contentType(ContentType.JSON)
	                .body(contact)
	        .when()
	                .post(routes.ADD_CONTACT);
	    }
	   
	   public static Response getContactList(String token) {

		    return given()
		            .auth().oauth2(token)

		    .when()
		            .get(routes.GET_CONTACTS);
		}

	   public static Response getContact(String token, String contactId) {

		    return given()
		            .auth().oauth2(token)
		            .pathParam("contactId", contactId)
		    .when()
		            .get(routes.CONTACT_BY_ID);
		}
	   
	   public static Response updateContact(String token,String contactId,Contact contact) {

           return given()
.auth().oauth2(token)
.contentType(ContentType.JSON)
.pathParam("contactId", contactId)
.body(contact)
.when()
.put(routes.CONTACT_BY_ID);
}
	   
	   public static Response patchContact(String token, String contactId, Map<String, Object> requestBody) {

return given()
.auth().oauth2(token)
.contentType(ContentType.JSON)
.pathParam("contactId", contactId)
.body(requestBody)

.when()
.patch(routes.CONTACT_BY_ID);
}
	   
	   
	  

}
