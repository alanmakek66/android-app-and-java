package com.example.batteryui.batteryui.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.function.Function;           
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.batteryui.batteryui.model.batterymodel;
import com.example.batteryui.batteryui.model.batteryshd;
import com.example.batteryui.batteryui.model.cucCounter;
import com.example.batteryui.batteryui.model.cucModel;
import com.example.batteryui.batteryui.service.batteryapi;

@RestController
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.OPTIONS})
@RequestMapping("/api")
public class batteryController {

    @Autowired
    private batteryapi batteryapi;
    
    @GetMapping("/battery")
    public List<batterymodel> getbattery(){
        return batteryapi.data2();
    }
    @GetMapping("/batterymapping")
    public List<batterymodel> getbatterymapping(){
       List<batterymodel> latestDevices= apimapping(getbattery());
       List<batterymodel> latestDevices2= setloction(latestDevices);
        return latestDevices2;
    }
    @GetMapping("/getshd")
    public List<batteryshd> getshd(){
       
        return batteryapi.datashd();
    }


    public List<batterymodel> setloction(List<batterymodel> data){
    for(batterymodel device : data){  // 改用 for-each 更乾淨
        String deviceId = device.getDeviceid();
        if (deviceId == null) {
            device.setLocation("UNKNOWN");
            continue;
        }
        
        String result;
        int lastDashIndex = deviceId.lastIndexOf("-");
        if (lastDashIndex > 0) {
            result = deviceId.substring(0, lastDashIndex);
        } else {
            result = deviceId;
        }
        
        if (result.contains("CUC-AIR1")) {
            result = "CUC-AIR";
        }
        
        device.setLocation(result);
    }
    return data;
}

    public List<batterymodel> apimapping(List<batterymodel> data){
        List<batterymodel> latestDevices = data.stream()
    .collect(Collectors.toMap(
        batterymodel::getDeviceid,   
        Function.identity(),           
        (first, second) -> first        
    ))
    .values()                           
    .stream()
    .sorted(Comparator.comparing(batterymodel::getTime).reversed()) 
    .collect(Collectors.toList());
        return latestDevices;
    }
    @GetMapping("/counterdata")
    private List<cucCounter> getdatacounter(){
        List<cucCounter> data1 = new ArrayList<>(Arrays.asList(gettst1counter(),getcab1counter(),getcen1counter(),getair1counter(),getocp1counter()));
        return data1;

    }
    @GetMapping("/gettst1count")
    private cucCounter gettst1counter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(batteryapi.gettstdata().size());
        c1.setCucid("CUC-TST");
        c1.setUsage(counter);
        return c1;
    
    }
    @GetMapping("/getcab1count")
    private cucCounter getcab1counter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(batteryapi.getcabdata().size());
        c1.setCucid("CUC-CAB");
        c1.setUsage(counter);
        return c1;
    
    }
    @GetMapping("/getcen1count")
    private cucCounter getcen1counter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(batteryapi.getcendata().size());
        c1.setCucid("CUC-CEN");
        c1.setUsage(counter);
        return c1;
    
    }
    @GetMapping("/getopc1count")
    private cucCounter getocp1counter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(batteryapi.getocpdata().size());
        c1.setCucid("CUC-OPC");
        c1.setUsage(counter);
        return c1;
    
    }
    @GetMapping("/getair1count")
    private cucCounter getair1counter(){
        cucCounter c1 = new cucCounter();
        String counter = String.valueOf(batteryapi.getairdata().size());
        c1.setCucid("CUC-AIR1");
        c1.setUsage(counter);
        return c1;
    
    }
    
}
