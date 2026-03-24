package com.example.fordicition.diction.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.fordicition.diction.dictmodel;
import com.example.fordicition.diction.dictpax;
import com.example.fordicition.diction.dictpaxrepo;
import com.example.fordicition.diction.dictrepo;
import com.example.fordicition.diction.service.dictService;
import com.example.fordicition.diction.service.paxdictService;

@RestController
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.OPTIONS})
public class postmethodController {

    @Autowired
    private dictrepo dictrepo;
    @Autowired
    private dictpaxrepo dictpaxrepo;
    @Autowired
    private dictService dictService;
    @Autowired
    private paxdictService paxdictService;

    @GetMapping("hello")
    public String hello(){
        return "hello";
    }
    @PostMapping("/editdict")
    public String dictionary(@RequestBody String str ){
        List<String> str1 = new ArrayList<>(Arrays.asList(str.split(";;")));
        List<String> str2 = new ArrayList<>(Arrays.asList(str.split(";;")));
        dictmodel d1 = new dictmodel();

       

        dictmodel d11 = dictrepo.save(d1);
        System.out.println(str);
        
        return "123";
    }
    @GetMapping("/dictdata")
    public List<dictmodel> ddd(){
        return dictrepo.findAll();
    }

   @GetMapping("/initialization")
   public List<dictmodel> initialization() {
    dictmodel d1 = new dictmodel();
    List<String> st1 = new ArrayList<>(Arrays.asList("東湧=東涌","鰂魚湧=鰂魚涌","元=港元","蚊=港元","張飛=張車票"));
    d1.setTranslatelist(st1);   
    // 如果你希望一開始就帶一些資料：
    // d1.setSource(new ArrayList<>(List.of("apple", "banana")));
    // d1.setTarget(new ArrayList<>(List.of("蘋果", "香蕉")));

    dictrepo.save(d1);
    return dictrepo.findAll();
}

    @GetMapping("/initializationpax")
    private List<dictpax> inpax(){
        dictpax d1 = new dictpax();
        List<String> str1 = new ArrayList<>(Arrays.asList("&#39;t='t"));
        d1.setTranslatelist(str1);
        dictpaxrepo.save(d1);
        return dictpaxrepo.findAll();
        
    }

    @GetMapping("/adddictdata")
    public List<dictmodel> adddictdata(){
        dictService.addToSourceAllowDuplicate("大大大=大大大大");
        return dictrepo.findAll();

    }
    @PostMapping("/adddatastaff")
    public List<dictmodel> adddatastaff(@RequestBody String str){
        dictService.addToSourceAllowDuplicate(str);
        return dictrepo.findAll();
    }
    @PostMapping("/adddatapax")
    public List<dictpax> adddatapax(@RequestBody String str){
        paxdictService.addToSourceAllowDuplicate(str);
        return dictpaxrepo.findAll();
    }
    @GetMapping("/displayList")
    public List<dictmodel> displayList(){
        return dictrepo.findAll();
    }
    @GetMapping("/displaypaxList")
    public List<dictpax> displaypaxlist(){
        return dictpaxrepo.findAll();
    }

    @GetMapping("/dellatestaff")
    public List<dictmodel> dellatestaff(){
        dictService.removeLastFromTranslatelist();
        return dictrepo.findAll();
    }
    @GetMapping("/dellatepax")
    public List<dictpax> dellatepax(){
        paxdictService.removeLastFromTranslatelist();
        return dictpaxrepo.findAll();
    }

}
