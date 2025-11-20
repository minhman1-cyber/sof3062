package com.example.sd20204sof3062.controller;

import com.example.sd20204sof3062.entity.Account;
import com.example.sd20204sof3062.repository.AccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterController {
    @Autowired
    AccountRepo accountRepo;

    @Autowired
    PasswordEncoder passwordEncoder;

    @GetMapping()
    public String register(){
        return "/register";
    }

    @PostMapping("/registering")
    public String registering(Account account){
        System.out.println(123);
        account.setPassword(passwordEncoder.encode(account.getPassword()));
        System.out.println(account.getPassword());
        accountRepo.save(account);
        return "redirect:/login";
    }
}
