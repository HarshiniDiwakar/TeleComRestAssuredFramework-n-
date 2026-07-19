package com.endpoints;

public class routes {
	

	    
	    public static final String BASE_URL ="https://thinking-tester-contact-list.herokuapp.com";

	    
	    public static final String ADD_USER =BASE_URL + "/users";

	    public static final String LOGIN =BASE_URL + "/users/login";

	    public static final String GET_USER_PROFILE = BASE_URL + "/users/me";

	    public static final String UPDATE_USER = BASE_URL + "/users/me";

	    public static final String LOGOUT =BASE_URL + "/users/logout";

	    public static final String ADD_CONTACT =BASE_URL + "/contacts";

	    public static final String GET_CONTACTS = BASE_URL + "/contacts";

	    public static final String CONTACT_BY_ID =BASE_URL + "/contacts/{contactId}";
	}


