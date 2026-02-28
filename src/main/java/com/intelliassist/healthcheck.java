package com.intelliassist;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class healthcheck {

    @GetMapping("/health-check")
    public String healtcheck() {
     return "it is working";
}
             }