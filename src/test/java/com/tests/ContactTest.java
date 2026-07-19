package com.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.base.TestData;
import com.endpoints.ContactEndpoints;
import com.endpoints.UserEndpoints;
import com.payloadPOJO.Contact;

import io.restassured.response.Response;

public class ContactTest {
 
  @Test(priority =5,dependsOnGroups = "login")
  public void addContact() {

      Contact contact = new Contact( "John","Doe",
              "1995-08-22",
              "john@example.com",
              "9876543210",
              "Street 1",
              "Street 2",
              "Chennai",
              "Tamil Nadu",
              "600001",
              "India"
      );

      Response response =ContactEndpoints.addContact(TestData.token, contact);

      response.then().log().all();

      response.then().statusCode(201);

      TestData.contactId = response.jsonPath().getString("_id");
      System.out.println(TestData.contactId);

      AssertJUnit.assertEquals(response.jsonPath().getString("firstName"), "John");
      AssertJUnit.assertEquals(response.jsonPath().getString("lastName"), "Doe");
      AssertJUnit.assertEquals(response.jsonPath().getString("city"), "Chennai");

     
  }
  
  @Test(priority =6,dependsOnMethods = "addContact")
  public void getContactList() {

      Response response =ContactEndpoints.getContactList(TestData.token);

      response.then().log().all();

      response.then().statusCode(200);
      
      List<String> firstNames =response.jsonPath().getList("firstName");

    	AssertJUnit.assertTrue(firstNames.contains("John"));
  }
  
  @Test(priority =7,dependsOnMethods="addContact")
  public void getContact() {

      Response response = ContactEndpoints.getContact(TestData.token,TestData.contactId);

      response.then().statusCode(200);

     
  }
  
  @Test(priority = 8,dependsOnMethods = "addContact")
  public void updateContact() {

      Contact updatedContact = new Contact(
              "John",
              "Smith",
              "1995-08-22",
              "johnsmith@example.com",
              "9999999999",
              "New Street",
              "Apartment 10",
              "Bangalore",
              "Karnataka",
              "560001",
              "India"
      );

      Response response = ContactEndpoints.updateContact( TestData.token,TestData.contactId,updatedContact );

      response.then().log().all();
      response.then().statusCode(200);

     
      AssertJUnit.assertEquals(response.jsonPath().getString("email"),"johnsmith@example.com");
      
  }
  
  @Test(priority =9,dependsOnMethods = "updateContact")
  public void patchContact() {

      Map<String, Object> patchBody = new HashMap();

      patchBody.put("firstName", "Anna");
      

      Response response = ContactEndpoints.patchContact(
              TestData.token,
              TestData.contactId,
              patchBody);

      response.then().log().all();

      response.then().statusCode(200);

    AssertJUnit.assertEquals(response.jsonPath().getString("firstName"), "Anna");
 
  }
  
  @Test(priority =10,dependsOnMethods = "updateContact")
  public void logout() {

      Response response = UserEndpoints.logout(TestData.token);

      response.then().log().all();

      response.then().statusCode(200);

      
  }
  }

