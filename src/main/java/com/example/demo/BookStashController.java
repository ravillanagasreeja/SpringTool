package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookStashController {
@GetMapping("/")
public String home()
{
return "Welcome to KLH Library";
}

@GetMapping("/books")
public String book()
{
return "C++,java,python";
}
@GetMapping("/user")
public String user()
{
return "2510030173, sreeja,cse,klh";
}


}