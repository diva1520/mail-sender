package com.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/send")
    public String sendEmail() {

        emailService.sendMail(
                "strdivagar@gmail.com",
                "Spring Boot Mail Test",
                "Dei! Spring Boot irundhu mail vandhuduchu 😄"
        );

        return "Mail Sent Successfully da!";
    }
}

