package com.whatsapp.massage.pratice;

import java.io.Serializable;

public class User implements Serializable {
   
	int userId;
	String userName;
	String email;
	transient String password;
}
