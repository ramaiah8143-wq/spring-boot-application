package com.example.demo;

public class HelloWorldBean {
private String message;
    public HelloWorldBean(String message){
        this.message = message;
    }
    public void setMessage(String message){
        this.message=message;
    }
    public String toString(){
        return  String.format("helloworldbean [message =%s] ",message);
    }
}

