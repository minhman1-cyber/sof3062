package com.example.sd20204sof3062.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class TestAuthorizeController {
    @GetMapping("/user")
    public String userController(){
        return "Hello user";
    }

    @GetMapping("/admin")
    public String adminController(){
        return "Hello Admin";
    }

    @GetMapping("/dashboard") // ca user va admin deu vao duoc
    public String dashboardController(){
        return "Hello Dashboard";
    }
    @GetMapping("/public") // khong can login cung vao duoc
    public String publicController(){
        return "Hello Public";
    }
}
