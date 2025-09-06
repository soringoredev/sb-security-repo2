package com.example.StartTest.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Salut {

    @GetMapping("/start")
    String nume() {
        return "Sorin Gore";
    }

}
