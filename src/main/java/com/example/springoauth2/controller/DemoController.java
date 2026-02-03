package com.example.springoauth2.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {
	
	private static final Logger log = LoggerFactory.getLogger(DemoController.class);
	
	@GetMapping("/public/test")
	public String test() {
	    log.info("Hello from Spring Boot!");
	    log.error("This is another error log from DemoController");
	    log.error("Database failed to connect");
	    log.error("UserService encountered error");

	    log.warn("This is warn log");
	    log.error("This is error log");
	    return "OK";
	}
	
	@Value("${server.port:unknown}")
    private String port;

    @GetMapping("/public/who")
    public String who() {
        return "Handled by server on port: " + port;
    }

    @GetMapping("/public")
    public String publicApi() {
        return "This is a PUBLIC API - Accessible without authentication.";
    }

    /**
     * Requires authentication via Google OAuth2.
     * The @AuthenticationPrincipal annotation injects the details of the logged-in user.
     */
    @GetMapping("/private")
    public String privateApi(@AuthenticationPrincipal OAuth2User oauth2User) {
        
        // Extract user details from the OAuth2User object
        String name = oauth2User.getAttribute("name");
        String email = oauth2User.getAttribute("email");

        return "Welcome to the PRIVATE API, " + name + "! Your email is: " + email;
    }
}
