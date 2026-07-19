package com.endpoints;

import com.payloadPOJO.Login;
import com.payloadPOJO.User;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class UserEndpoints {

	    public static Response addUser(User payload)
	    {
              return given()
                       .contentType(ContentType.JSON)
                       .body(payload)
                    .when()
                       .post(routes.ADD_USER);}
	        
	public static Response getUserProfile(String token) {

              return given()
            		  .header("Authorization", "Bearer " + token)
                 .when()
                      .get(routes.GET_USER_PROFILE);
}

public static Response updateUser(String token, User user) {

    return given()
            .auth().oauth2(token)
            .contentType(ContentType.JSON)
            .body(user)
    .when()
            .patch(routes.UPDATE_USER);
}

public static Response UserLogin( Login login) {

    return given()
            
            .contentType(ContentType.JSON)
            .body(login)
    .when()
            .post(routes.LOGIN);
}

public static Response logout(String token) {

    return given()
            .auth()
            .oauth2(token)

    .when()
            .post(routes.LOGOUT);
}


}


