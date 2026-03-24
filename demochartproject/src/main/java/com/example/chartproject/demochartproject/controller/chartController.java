package com.example.chartproject.demochartproject.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.chartproject.demochartproject.Repo.usageRepo;
import com.example.chartproject.demochartproject.model.cucCounter;
import com.example.chartproject.demochartproject.service.apiService;

@RestController
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.OPTIONS})
public class chartController {
    @Autowired
    private apiService apiService;
    @Autowired
    private usageRepo usageRepo;

    

     @GetMapping("/counterdata")
    private List<cucCounter> getdatacounter(){
        List<cucCounter> data1 = new ArrayList<>(Arrays.asList(gettst1counter(),getCAB1counter(),getAIR1counter(),gettkocounter(),getocpcounter(),getcencounter()));
        return data1;

    } 

    @GetMapping("/gettst1count")
    private cucCounter gettst1counter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(apiService.gettstdata().size());
        c1.setCucid("CUC-TST");
        c1.setUsage(counter);
        return c1;
    
    }
    @GetMapping("/getcab1count")
    private cucCounter getCAB1counter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(apiService.getCAB1data().size());
        c1.setCucid("CUC-CAB");
        c1.setUsage(counter);
        return c1;
    
    }
    @GetMapping("/getair1count")
    private cucCounter getAIR1counter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(apiService.getAIR1data().size());
        c1.setCucid("CUC-AIR");
        c1.setUsage(counter);
        return c1;
    
    }
    @GetMapping("/gettkocount")
    private cucCounter gettkocounter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(apiService.gettkodata().size());
        c1.setCucid("CUC-TKO");
        c1.setUsage(counter);
        return c1;
    
    }
    @GetMapping("/getocpcount")
    private cucCounter getocpcounter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(apiService.getOCP1data().size());
        c1.setCucid("CUC-OCP");
        c1.setUsage(counter);
        return c1;
    
    }
    @GetMapping("/getcencount")
    private cucCounter getcencounter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(apiService.getcendata().size());
        c1.setCucid("CUC-CEN");
        c1.setUsage(counter);
        return c1;
    
    }
    
}
