package com.example.batteryui.batteryui.view;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.batteryui.batteryui.controller.batteryController;
import com.example.batteryui.batteryui.model.batterymodel;
import com.example.batteryui.batteryui.model.batteryshd;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/mtrcuc")
public class viewController {
    @Autowired
    private batteryController batteryController;


    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        if ("mtr".equals(username) && "cuc".equals(password)) {
            session.setAttribute("loggedIn", true); // 設置登錄狀態
            return "redirect:/mtrcuc/main"; // 登錄成功，重定向到 edit 頁面
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login"; // 登錄失敗，返回登錄頁面
        }
    }

    @GetMapping("/monitor")
    public String showMonitor(Model model) {
        
        List<batterymodel> latestDevices = batteryController.getbatterymapping();

        // 放進 Model 給 Thymeleaf 用
        model.addAttribute("devices", latestDevices);
        model.addAttribute("total", latestDevices.size());
        model.addAttribute("lastUpdate", 
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        

        return "index"; // templates/monitor.html
    }

    @GetMapping("/monitor_v3")
    public String showMonitornew2(Model model) {
        
        List<batteryshd> latestDevices = batteryController.getshd();

        // 放進 Model 給 Thymeleaf 用
        model.addAttribute("devices", latestDevices);
        model.addAttribute("total", latestDevices.size());
        model.addAttribute("lastUpdate", 
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        

        return "index_new"; 
    }


    @GetMapping("/monitor_v2")
    public String showMonitornew(Model model) {
        
        List<batterymodel> latestDevices = batteryController.getbatterymapping();

        // 放進 Model 給 Thymeleaf 用
        model.addAttribute("devices", latestDevices);
        model.addAttribute("total", latestDevices.size());
        model.addAttribute("lastUpdate", 
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        

        return "index_new"; 
    }

    @GetMapping("/")
    public String main(HttpSession session) {
        Boolean loggedIn = (Boolean) session.getAttribute("loggedIn");
        if (loggedIn != null && loggedIn) {
            return "main"; // 返回 edit.html
        } else {
            return "redirect:/mtrcuc/login"; // 未登錄，重定向到登錄頁面
        }
    }
    @GetMapping("/a")
    public String a() {
            return "a" ;
        }
    @GetMapping("/b")
    public String b() {
            return "b" ;
        }
    @GetMapping("/chart")
    public String chart() {
            return "chart" ;
        }
    
    
}
