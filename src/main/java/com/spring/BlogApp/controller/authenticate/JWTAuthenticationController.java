package com.spring.BlogApp.controller.authenticate;

import com.spring.BlogApp.util.JWTUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class JWTAuthenticationController {

    private final AuthenticationManager authenticationManager;

    private final JWTUtil jwtUtil;

    public JWTAuthenticationController(AuthenticationManager authenticationManager, JWTUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/authenticate")
    public String authenticateUser(@RequestParam String username, @RequestParam String password) {
         try {
             authenticationManager
                     .authenticate(new UsernamePasswordAuthenticationToken(username, password));
             return jwtUtil.generateToken(username);
         } catch (Exception exception) {
             throw exception;
         }
    }
}
