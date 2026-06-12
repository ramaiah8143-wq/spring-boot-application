package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
//contoller
@RestController
public class helloWorldController  {
    //Get method
    //URI
    //method -"/hello-world"

    @GetMapping(path = "/hello-world")
    public String helloWorld() {
        return "Hello World";
    }

    public HelloWorldBean helloworldbean(){

    }


}
