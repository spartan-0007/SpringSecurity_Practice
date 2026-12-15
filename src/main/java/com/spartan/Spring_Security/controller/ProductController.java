package com.spartan.Spring_Security.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("api/product")
public class ProductController {


    @PostMapping("/add")

    public String addProduct(){

        return ("Product is being added");
    }


    @GetMapping("/get")
   public ResponseEntity<String> getProducts(){

        return ResponseEntity.ok("Product Fetched Successfully");
   }
//
//   @GetMapping("/csrf")
//    public CsrfToken getToken(CsrfToken csrfToken){
//
//        return csrfToken;
//    }



}
