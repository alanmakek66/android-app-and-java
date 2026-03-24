package com.example.chartproject.demochartproject.View;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.service.annotation.GetExchange;

@Controller

public class viewController {

    @GetMapping("/index1")
    public String index1(){
        return "index" ;
    }

    @GetMapping("/index2")
    public String index2(){
        return "index2";
    }    
}
