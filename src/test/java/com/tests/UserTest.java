package com.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;


import com.base.TestData;
import com.endpoints.UserEndpoints;
import com.payloadPOJO.Login;

import com.payloadPOJO.User;
import com.utilities.RandomDataGenerator;

import io.restassured.response.Response;

public class UserTest {
  @Test(priority =1)
  public void addUser() {
	
	      String email = RandomDataGenerator.randomEmail();
	      User user=new User("Test", "User",email, "myPassword");
          
	      TestData.email = email;
	      
	      Response response=UserEndpoints.addUser(user);
	      TestData.token = response.jsonPath().getString("token");

	      response.then().log().all();
	      
	      AssertJUnit.assertEquals(response.getStatusCode(),201);
	      
	      AssertJUnit.assertEquals( response.jsonPath().getString("user.firstName"),"Test");
	      

	  }
  
  @Test(priority =2,dependsOnMethods="addUser")
  public void getUserProfile() {

      Response response = UserEndpoints.getUserProfile(TestData.token);

      response.then().log().all();

      response.then().statusCode(200);
  }
  
  @Test(priority =3,dependsOnMethods = "getUserProfile")
  public void updateUser() {

      User updatedUser = new User( "Updated","User",TestData.email,"myPassword" );

      Response response = UserEndpoints.updateUser(TestData.token, updatedUser);

      response.then().log().all();
      response.then().statusCode(200);

      AssertJUnit.assertEquals(response.jsonPath().getString("firstName"), "Updated");
      
  }
  
  @Test(priority =4,dependsOnMethods="updateUser",groups="login")
  public void testLogin() {

      Login login = new Login(TestData.email,"myPassword" );

      Response response = UserEndpoints.UserLogin(login);
      TestData.token = response.jsonPath().getString("token");

      response.then().log().all();
      response.then().statusCode(200);

      AssertJUnit.assertEquals(response.jsonPath().getString("user.firstName"), "Updated");
      
  }
  }

