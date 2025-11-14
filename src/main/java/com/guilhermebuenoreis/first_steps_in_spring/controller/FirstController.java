package com.guilhermebuenoreis.first_steps_in_spring.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/firstController")
public class FirstController {
   
    @GetMapping("/firstMethod")
    public String firstMethod() {
        return "Olá mundo";
    }

    @GetMapping("/firstMethodWithParams/{id}")
    public String firstMethodWithParams(@PathVariable String id) {
        return "O paramétro é: " + id;
    }

    @GetMapping("/methodWithQueryParasm")
    public String methodWithQueryParasm(@RequestParam String id) {
        return "O paramétro passado com query params é: " + id;
    }

    @GetMapping("/methodWithQueryParasm2")
    public String methodWithQueryParasm2(@RequestParam Map<String, String> allParams) {
        return "O paramétro passado com query params é: " + allParams.entrySet();
    }

    @PostMapping("/methodWithBodyParams")
    public String methodWithBodyParams(@RequestBody User user) {
        return "Os dados enviados no body foram: " + user.username();
    }

    @PostMapping("/methodWithHeadersParams")
    public String methodWithHeadersParams(@RequestHeader("name") String name) {
        return "Os dados enviados no body foram: " + name;
    }

    @GetMapping("/methodWithResponseEntity/{id}")
    public ResponseEntity<Object> methodWithResponseEntity(@PathVariable Long id) {
        var user = new User("GuilhermeBueno");

        if(id > 5) {
            return ResponseEntity.status(HttpStatus.OK).body(user);
        } 

        return ResponseEntity.badRequest().body("Numero menor que 5");
    }

    record User(String username) {
    }
}
