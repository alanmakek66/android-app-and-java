package com.example.batteryshd;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.batteryshd.model.Batterymodel;
import com.example.batteryshd.model.Batteryshd;
import com.example.batteryshd.repo.BatterymodelRepo;
import com.example.batteryshd.repo.BatteryshdRepo;
import com.example.batteryshd.service.batteryapi;

@Component
@RestController
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.OPTIONS})
public class BatteryTask {
    @Autowired
    private batteryapi batteryapi;
    @Autowired
    private BatteryshdRepo batteryshdRepo;
    @Autowired
    private BatterymodelRepo batterymodelRepo;

    @Scheduled(fixedRate = 800000)
    public void doSomethingEveryHour() {
        List<Batterymodel> latestDevices= apimapping(getbattery());
       List<Batterymodel> latestDevices2= setloction(latestDevices);
        batterymodelRepo.deleteAll();
        batterymodelRepo.saveAll(latestDevices2);
    
        System.out.println("Scheduled  → " + System.currentTimeMillis());
        
    }

    @GetMapping("/findshd")
    public List<Batterymodel> findshd(){
        List<Batterymodel> latestDevices2=batterymodelRepo.findAll();
        
        
        return latestDevices2;
    }



    @GetMapping("/tryget")
public String debugSave() {  // 暫時改成回傳 String 方便 debug
    Batteryshd model = new Batteryshd();
    model.setDeviceid("TEST-DEV-" + System.currentTimeMillis());
    model.setBatterylevel("85%");
    model.setTime("2026-01-22T16:00:00");
    model.setBatteryStatus("Charging");
    model.setLocation("Sau Mau Ping");

    Batteryshd saved = batteryshdRepo.save(model);

    if (saved.getId() != null) {
        return "儲存成功！MongoDB _id = " + saved.getId().toHexString();
    } else {
        return "儲存失敗，saved.getId() 還是 null";
    }
}

    @GetMapping("/battery")
    public List<Batterymodel> getbattery(){
        return batteryapi.data2();
    }
    @GetMapping("/batterymapping")
    public List<Batterymodel> getbatterymapping(){
       List<Batterymodel> latestDevices= apimapping(getbattery());
       List<Batterymodel> latestDevices2= setloction(latestDevices);
        return latestDevices2;
    }

    public List<Batterymodel> setloction(List<Batterymodel> data){
    for(Batterymodel device : data){  // 改用 for-each 更乾淨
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

    public List<Batterymodel> apimapping(List<Batterymodel> data){
        List<Batterymodel> latestDevices = data.stream()
    .collect(Collectors.toMap(
        Batterymodel::getDeviceid,   
        Function.identity(),           
        (first, second) -> first        
    ))
    .values()                           
    .stream()
    .sorted(Comparator.comparing(Batterymodel::getTime).reversed()) 
    .collect(Collectors.toList());
        return latestDevices;
    }
    
}
