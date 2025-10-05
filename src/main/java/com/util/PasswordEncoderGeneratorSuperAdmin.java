package com.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordEncoderGeneratorSuperAdmin {
//    public static void main(String[] args) {
//        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
//        String rawPassword = "super123";  // choose your password
//        String encodedPassword = passwordEncoder.encode(rawPassword);
//        System.out.println("Encoded password: " + encodedPassword);
//    }
	
	public static void main(String[] args) {
	    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	    String encoded = "$2a$10$Ap00KL/CNXpyOpr6yKaDL.xuqK5nbhLN6g/0sWvqojC1a.0cedJD2";
	    System.out.println(encoder.matches("admin123", encoded)); // should print true
	}

}
