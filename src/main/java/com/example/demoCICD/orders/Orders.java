package com.example.demoCICD.orders;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController()
@RequestMapping("orders")
public class Orders {

    @GetMapping("/all")
    public List<String> products(){
        return Arrays.asList("Samsung", "apple", "LG", "Release 1");
    }
}
