package com.udemy.springboot.demo.mycoolapp.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {


    @GetMapping("/")
    public String sayhello() {
        return "Hello World";
    }

    @GetMapping("/GoodBye")
    public String sayGoodBye(){
        return "Goodbye World";
    }
}
