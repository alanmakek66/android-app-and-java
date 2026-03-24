package com.example.chartproject.demochartproject.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Component
@Document(collection = "languageList")
public class LanguageList {
    //String[] languageList = {"切換普通話", "切換法語", "切換西班牙語","切換英語","切換日語","切換韓語","切換印尼語",
    //"切換阿拉伯語","切換廣東話","切換菲律賓語","切換德語","切換印度語","切換馬來西亞語","切換荷蘭語","切換俄語","切換泰語","切換越南語"};
    private String English;
    private String Keroan;
    private String Putonghua;
    private String Japanese;
    private String Spain;
    private String Germany;
    private String India;
    private String Russia;
    private String Viet;
    private String French;
    private String Indniesa;
    private String Filipino;
    private String Thai;
    private String Cantonese;
    private String Arbi;
    private String Malaysia;
    private String Netherlands;
    
}
