package com.example.chartproject.demochartproject.Task;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.chartproject.demochartproject.Repo.AllstationRepo;
import com.example.chartproject.demochartproject.Repo.LanguageAllCounter;
import com.example.chartproject.demochartproject.Repo.LanguageCounterShdRepo;
import com.example.chartproject.demochartproject.Repo.usageRepo;
import com.example.chartproject.demochartproject.controller.chartController;
import com.example.chartproject.demochartproject.model.Allstation;
import com.example.chartproject.demochartproject.model.LanguageList;
import com.example.chartproject.demochartproject.model.cucCounter;
import com.example.chartproject.demochartproject.model.cucLanguageCounter;
import com.example.chartproject.demochartproject.model.languageCounter;
import com.example.chartproject.demochartproject.service.apiService;

@Component
@RestController
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.OPTIONS})
@RequestMapping("/task")
public class taskshd {
    @Autowired
    private usageRepo usageRepo;
    @Autowired
    private chartController chartController1;
    @Autowired
    private apiService apiService;
    @Autowired
    private LanguageCounterShdRepo languageCounterShdRepo;
    @Autowired
    private AllstationRepo allstationRepo;

    

    String[] languageList = {"切換普通話", "切換法語", "切換西班牙語","切換英語","切換日語","切換韓語","切換印尼語",
    "切換阿拉伯語","切換廣東話","切換菲律賓語","切換德語","切換印度語","切換馬來西亞語","切換荷蘭語","切換俄語","切換泰語","切換越南語"};
    String [] apiList = {"https://cenetscab-573965582201.asia-east1.run.app/ets1","https://tko-573965582201.asia-east1.run.app/gettkodata1","https://cenetscab-573965582201.asia-east1.run.app/cen1","https://cenetscab-573965582201.asia-east1.run.app/cab1","https://hokairocp-573965582201.asia-east1.run.app/getair1","https://hokairocp-573965582201.asia-east1.run.app/ocp1"};



    @Scheduled(fixedRate = 500000)
    public void test1(){
        int d1 = getshdlangshd().size();
        System.out.println("test 123"+d1);
    }

    @GetMapping("/datacounterCEN")
    public cucLanguageCounter getdatacounterCEN1(){
        cucLanguageCounter conuterOfstop = new cucLanguageCounter();
        conuterOfstop.setCucid("CUC-CEN");
        int pucounter = 0;
        int frcounter = 0;
        int spcounter = 0;
        int engcounter = 0;
        int jpcounter = 0;
        int krcounter = 0;
        int indcounter = 0;
        int arconunter =0;
        int cantoncounter = 0;
        int phcounter = 0;
        int decounter = 0;
        int inincounter = 0;
        int malycounter = 0;
        int holandcounter = 0;
        int russiacounter = 0;
        int thaicounter = 0;
        int viecounter = 0;
            for (int j = 0; j<apiService.getcendata().size();j++){
            String data1 = String.join(", ", apiService.getcendata().get(j).getStafflog());
            String result = findLatestWord(data1, languageList);
            if("切換普通話".equals(result)){
                pucounter ++;
            }
            if("切換法語".equals(result)){
                frcounter ++;
            }
            if("切換西班牙語".equals(result)){
                spcounter ++;
            }
            if("切換英語".equals(result)){
                engcounter ++;
            }
            if("切換日語".equals(result)){
                jpcounter ++;
            }
            if("切換韓語".equals(result)){
                krcounter ++;
            }
            if("切換印尼語".equals(result)){
                indcounter ++;
            }if("切換阿拉伯語".equals(result)){
                arconunter ++;
            }
            if("切換廣東話".equals(result)){
                cantoncounter ++;
            }
            if("切換菲律賓語".equals(result)){
                phcounter ++;
            }if("切換德語".equals(result)){
                decounter ++;
            }if("切換印度語".equals(result)){
                inincounter ++;
            }if("切換馬來西亞語".equals(result)){
                malycounter ++;
            }if("切換荷蘭語".equals(result)){
                holandcounter ++;
            }if("切換俄語".equals(result)){
                russiacounter ++;
            }if("切換泰語".equals(result)){
                thaicounter ++;
            }if("切換越南語".equals(result)){
                viecounter ++;
            }
            

        }

        
        LanguageList list1 = new LanguageList();
        list1.setArbi(String.valueOf(arconunter));
        list1.setCantonese(String.valueOf(cantoncounter));
        list1.setEnglish(String.valueOf(engcounter));
        list1.setFrench(String.valueOf(frcounter));
        list1.setGermany(String.valueOf(decounter));
        list1.setNetherlands(String.valueOf(holandcounter));
        list1.setIndia(String.valueOf(indcounter));
        list1.setIndniesa(String.valueOf(inincounter));
        list1.setJapanese(String.valueOf(jpcounter));
        list1.setKeroan(String.valueOf(krcounter));
        list1.setMalaysia(String.valueOf(malycounter));
        list1.setFilipino(String.valueOf(phcounter));
        list1.setPutonghua(String.valueOf(pucounter));
        list1.setRussia(String.valueOf(russiacounter));
        list1.setSpain(String.valueOf(spcounter));
        list1.setThai(String.valueOf(thaicounter));
        list1.setViet(String.valueOf(viecounter));
        conuterOfstop.setLanguageList(list1);
        return conuterOfstop;
    }

    @GetMapping("/datacounterTKO")
    public cucLanguageCounter getdatacounterTKO(){
        cucLanguageCounter conuterOfstop = new cucLanguageCounter();
        conuterOfstop.setCucid("CUC-TKO");
        int pucounter = 0;
        int frcounter = 0;
        int spcounter = 0;
        int engcounter = 0;
        int jpcounter = 0;
        int krcounter = 0;
        int indcounter = 0;
        int arconunter =0;
        int cantoncounter = 0;
        int phcounter = 0;
        int decounter = 0;
        int inincounter = 0;
        int malycounter = 0;
        int holandcounter = 0;
        int russiacounter = 0;
        int thaicounter = 0;
        int viecounter = 0;
            for (int j = 0; j<apiService.getcendata().size();j++){
            String data1 = String.join(", ", apiService.getcendata().get(j).getStafflog());
            String result = findLatestWord(data1, languageList);
            if("切換普通話".equals(result)){
                pucounter ++;
            }
            if("切換法語".equals(result)){
                frcounter ++;
            }
            if("切換西班牙語".equals(result)){
                spcounter ++;
            }
            if("切換英語".equals(result)){
                engcounter ++;
            }
            if("切換日語".equals(result)){
                jpcounter ++;
            }
            if("切換韓語".equals(result)){
                krcounter ++;
            }
            if("切換印尼語".equals(result)){
                indcounter ++;
            }if("切換阿拉伯語".equals(result)){
                arconunter ++;
            }
            if("切換廣東話".equals(result)){
                cantoncounter ++;
            }
            if("切換菲律賓語".equals(result)){
                phcounter ++;
            }if("切換德語".equals(result)){
                decounter ++;
            }if("切換印度語".equals(result)){
                inincounter ++;
            }if("切換馬來西亞語".equals(result)){
                malycounter ++;
            }if("切換荷蘭語".equals(result)){
                holandcounter ++;
            }if("切換俄語".equals(result)){
                russiacounter ++;
            }if("切換泰語".equals(result)){
                thaicounter ++;
            }if("切換越南語".equals(result)){
                viecounter ++;
            }
            

        }

        
        LanguageList list1 = new LanguageList();
        list1.setArbi(String.valueOf(arconunter));
        list1.setCantonese(String.valueOf(cantoncounter));
        list1.setEnglish(String.valueOf(engcounter));
        list1.setFrench(String.valueOf(frcounter));
        list1.setGermany(String.valueOf(decounter));
        list1.setNetherlands(String.valueOf(holandcounter));
        list1.setIndia(String.valueOf(indcounter));
        list1.setIndniesa(String.valueOf(inincounter));
        list1.setJapanese(String.valueOf(jpcounter));
        list1.setKeroan(String.valueOf(krcounter));
        list1.setMalaysia(String.valueOf(malycounter));
        list1.setFilipino(String.valueOf(phcounter));
        list1.setPutonghua(String.valueOf(pucounter));
        list1.setRussia(String.valueOf(russiacounter));
        list1.setSpain(String.valueOf(spcounter));
        list1.setThai(String.valueOf(thaicounter));
        list1.setViet(String.valueOf(viecounter));
        conuterOfstop.setLanguageList(list1);
        return conuterOfstop;
    }

    @GetMapping("/datacounterCAB")
    public cucLanguageCounter getdatacounterCAB(){
        cucLanguageCounter conuterOfstop = new cucLanguageCounter();
        conuterOfstop.setCucid("CUC-CAB");
        int pucounter = 0;
        int frcounter = 0;
        int spcounter = 0;
        int engcounter = 0;
        int jpcounter = 0;
        int krcounter = 0;
        int indcounter = 0;
        int arconunter =0;
        int cantoncounter = 0;
        int phcounter = 0;
        int decounter = 0;
        int inincounter = 0;
        int malycounter = 0;
        int holandcounter = 0;
        int russiacounter = 0;
        int thaicounter = 0;
        int viecounter = 0;
            for (int j = 0; j<apiService.getcendata().size();j++){
            String data1 = String.join(", ", apiService.getcendata().get(j).getStafflog());
            String result = findLatestWord(data1, languageList);
            if("切換普通話".equals(result)){
                pucounter ++;
            }
            if("切換法語".equals(result)){
                frcounter ++;
            }
            if("切換西班牙語".equals(result)){
                spcounter ++;
            }
            if("切換英語".equals(result)){
                engcounter ++;
            }
            if("切換日語".equals(result)){
                jpcounter ++;
            }
            if("切換韓語".equals(result)){
                krcounter ++;
            }
            if("切換印尼語".equals(result)){
                indcounter ++;
            }if("切換阿拉伯語".equals(result)){
                arconunter ++;
            }
            if("切換廣東話".equals(result)){
                cantoncounter ++;
            }
            if("切換菲律賓語".equals(result)){
                phcounter ++;
            }if("切換德語".equals(result)){
                decounter ++;
            }if("切換印度語".equals(result)){
                inincounter ++;
            }if("切換馬來西亞語".equals(result)){
                malycounter ++;
            }if("切換荷蘭語".equals(result)){
                holandcounter ++;
            }if("切換俄語".equals(result)){
                russiacounter ++;
            }if("切換泰語".equals(result)){
                thaicounter ++;
            }if("切換越南語".equals(result)){
                viecounter ++;
            }
            

        }

        
        LanguageList list1 = new LanguageList();
        list1.setArbi(String.valueOf(arconunter));
        list1.setCantonese(String.valueOf(cantoncounter));
        list1.setEnglish(String.valueOf(engcounter));
        list1.setFrench(String.valueOf(frcounter));
        list1.setGermany(String.valueOf(decounter));
        list1.setNetherlands(String.valueOf(holandcounter));
        list1.setIndia(String.valueOf(indcounter));
        list1.setIndniesa(String.valueOf(inincounter));
        list1.setJapanese(String.valueOf(jpcounter));
        list1.setKeroan(String.valueOf(krcounter));
        list1.setMalaysia(String.valueOf(malycounter));
        list1.setFilipino(String.valueOf(phcounter));
        list1.setPutonghua(String.valueOf(pucounter));
        list1.setRussia(String.valueOf(russiacounter));
        list1.setSpain(String.valueOf(spcounter));
        list1.setThai(String.valueOf(thaicounter));
        list1.setViet(String.valueOf(viecounter));
        conuterOfstop.setLanguageList(list1);
        return conuterOfstop;
    }

    @GetMapping("/datacounterTST")
    public cucLanguageCounter getdatacountertst(){
        cucLanguageCounter conuterOfstop = new cucLanguageCounter();
        conuterOfstop.setCucid("CUC-TST");
        int pucounter = 0;
        int frcounter = 0;
        int spcounter = 0;
        int engcounter = 0;
        int jpcounter = 0;
        int krcounter = 0;
        int indcounter = 0;
        int arconunter =0;
        int cantoncounter = 0;
        int phcounter = 0;
        int decounter = 0;
        int inincounter = 0;
        int malycounter = 0;
        int holandcounter = 0;
        int russiacounter = 0;
        int thaicounter = 0;
        int viecounter = 0;
            for (int j = 0; j<apiService.getcendata().size();j++){
            String data1 = String.join(", ", apiService.gettstdata().get(j).getStafflog());
            String result = findLatestWord(data1, languageList);
            if("切換普通話".equals(result)){
                pucounter ++;
            }
            if("切換法語".equals(result)){
                frcounter ++;
            }
            if("切換西班牙語".equals(result)){
                spcounter ++;
            }
            if("切換英語".equals(result)){
                engcounter ++;
            }
            if("切換日語".equals(result)){
                jpcounter ++;
            }
            if("切換韓語".equals(result)){
                krcounter ++;
            }
            if("切換印尼語".equals(result)){
                indcounter ++;
            }if("切換阿拉伯語".equals(result)){
                arconunter ++;
            }
            if("切換廣東話".equals(result)){
                cantoncounter ++;
            }
            if("切換菲律賓語".equals(result)){
                phcounter ++;
            }if("切換德語".equals(result)){
                decounter ++;
            }if("切換印度語".equals(result)){
                inincounter ++;
            }if("切換馬來西亞語".equals(result)){
                malycounter ++;
            }if("切換荷蘭語".equals(result)){
                holandcounter ++;
            }if("切換俄語".equals(result)){
                russiacounter ++;
            }if("切換泰語".equals(result)){
                thaicounter ++;
            }if("切換越南語".equals(result)){
                viecounter ++;
            }
            

        }

        
        LanguageList list1 = new LanguageList();
        list1.setArbi(String.valueOf(arconunter));
        list1.setCantonese(String.valueOf(cantoncounter));
        list1.setEnglish(String.valueOf(engcounter));
        list1.setFrench(String.valueOf(frcounter));
        list1.setGermany(String.valueOf(decounter));
        list1.setNetherlands(String.valueOf(holandcounter));
        list1.setIndia(String.valueOf(indcounter));
        list1.setIndniesa(String.valueOf(inincounter));
        list1.setJapanese(String.valueOf(jpcounter));
        list1.setKeroan(String.valueOf(krcounter));
        list1.setMalaysia(String.valueOf(malycounter));
        list1.setFilipino(String.valueOf(phcounter));
        list1.setPutonghua(String.valueOf(pucounter));
        list1.setRussia(String.valueOf(russiacounter));
        list1.setSpain(String.valueOf(spcounter));
        list1.setThai(String.valueOf(thaicounter));
        list1.setViet(String.valueOf(viecounter));
        conuterOfstop.setLanguageList(list1);
        return conuterOfstop;
    }

    @GetMapping("/datacounterAIR1")
    public cucLanguageCounter getdatacounterAIR1(){
        cucLanguageCounter conuterOfstop = new cucLanguageCounter();
        conuterOfstop.setCucid("CUC-AIR");
        int pucounter = 0;
        int frcounter = 0;
        int spcounter = 0;
        int engcounter = 0;
        int jpcounter = 0;
        int krcounter = 0;
        int indcounter = 0;
        int arconunter =0;
        int cantoncounter = 0;
        int phcounter = 0;
        int decounter = 0;
        int inincounter = 0;
        int malycounter = 0;
        int holandcounter = 0;
        int russiacounter = 0;
        int thaicounter = 0;
        int viecounter = 0;
            for (int j = 0; j<apiService.getOCP1data().size();j++){
            String data1 = String.join(", ", apiService.getcendata().get(j).getStafflog());
            String result = findLatestWord(data1, languageList);
            if("切換普通話".equals(result)){
                pucounter ++;
            }
            if("切換法語".equals(result)){
                frcounter ++;
            }
            if("切換西班牙語".equals(result)){
                spcounter ++;
            }
            if("切換英語".equals(result)){
                engcounter ++;
            }
            if("切換日語".equals(result)){
                jpcounter ++;
            }
            if("切換韓語".equals(result)){
                krcounter ++;
            }
            if("切換印尼語".equals(result)){
                indcounter ++;
            }if("切換阿拉伯語".equals(result)){
                arconunter ++;
            }
            if("切換廣東話".equals(result)){
                cantoncounter ++;
            }
            if("切換菲律賓語".equals(result)){
                phcounter ++;
            }if("切換德語".equals(result)){
                decounter ++;
            }if("切換印度語".equals(result)){
                inincounter ++;
            }if("切換馬來西亞語".equals(result)){
                malycounter ++;
            }if("切換荷蘭語".equals(result)){
                holandcounter ++;
            }if("切換俄語".equals(result)){
                russiacounter ++;
            }if("切換泰語".equals(result)){
                thaicounter ++;
            }if("切換越南語".equals(result)){
                viecounter ++;
            }
            

        }
        
        
        LanguageList list1 = new LanguageList();
        list1.setArbi(String.valueOf(arconunter));
        list1.setCantonese(String.valueOf(cantoncounter));
        list1.setEnglish(String.valueOf(engcounter));
        list1.setFrench(String.valueOf(frcounter));
        list1.setGermany(String.valueOf(decounter));
        list1.setNetherlands(String.valueOf(holandcounter));
        list1.setIndia(String.valueOf(indcounter));
        list1.setIndniesa(String.valueOf(inincounter));
        list1.setJapanese(String.valueOf(jpcounter));
        list1.setKeroan(String.valueOf(krcounter));
        list1.setMalaysia(String.valueOf(malycounter));
        list1.setFilipino(String.valueOf(phcounter));
        list1.setPutonghua(String.valueOf(pucounter));
        list1.setRussia(String.valueOf(russiacounter));
        list1.setSpain(String.valueOf(spcounter));
        list1.setThai(String.valueOf(thaicounter));
        list1.setViet(String.valueOf(viecounter));
        conuterOfstop.setLanguageList(list1);
        return conuterOfstop;
    }

    @GetMapping("/datacounterOCP")
    public cucLanguageCounter getdatacounterOCP(){
        cucLanguageCounter conuterOfstop = new cucLanguageCounter();
        conuterOfstop.setCucid("CUC-OCP");
        int pucounter = 0;
        int frcounter = 0;
        int spcounter = 0;
        int engcounter = 0;
        int jpcounter = 0;
        int krcounter = 0;
        int indcounter = 0;
        int arconunter =0;
        int cantoncounter = 0;
        int phcounter = 0;
        int decounter = 0;
        int inincounter = 0;
        int malycounter = 0;
        int holandcounter = 0;
        int russiacounter = 0;
        int thaicounter = 0;
        int viecounter = 0;
            for (int j = 0; j<apiService.getOCP1data().size();j++){
            String data1 = String.join(", ", apiService.getcendata().get(j).getStafflog());
            String result = findLatestWord(data1, languageList);
            if("切換普通話".equals(result)){
                pucounter ++;
            }
            if("切換法語".equals(result)){
                frcounter ++;
            }
            if("切換西班牙語".equals(result)){
                spcounter ++;
            }
            if("切換英語".equals(result)){
                engcounter ++;
            }
            if("切換日語".equals(result)){
                jpcounter ++;
            }
            if("切換韓語".equals(result)){
                krcounter ++;
            }
            if("切換印尼語".equals(result)){
                indcounter ++;
            }if("切換阿拉伯語".equals(result)){
                arconunter ++;
            }
            if("切換廣東話".equals(result)){
                cantoncounter ++;
            }
            if("切換菲律賓語".equals(result)){
                phcounter ++;
            }if("切換德語".equals(result)){
                decounter ++;
            }if("切換印度語".equals(result)){
                inincounter ++;
            }if("切換馬來西亞語".equals(result)){
                malycounter ++;
            }if("切換荷蘭語".equals(result)){
                holandcounter ++;
            }if("切換俄語".equals(result)){
                russiacounter ++;
            }if("切換泰語".equals(result)){
                thaicounter ++;
            }if("切換越南語".equals(result)){
                viecounter ++;
            }
            

        }
        
        
        LanguageList list1 = new LanguageList();
        list1.setArbi(String.valueOf(arconunter));
        list1.setCantonese(String.valueOf(cantoncounter));
        list1.setEnglish(String.valueOf(engcounter));
        list1.setFrench(String.valueOf(frcounter));
        list1.setGermany(String.valueOf(decounter));
        list1.setNetherlands(String.valueOf(holandcounter));
        list1.setIndia(String.valueOf(indcounter));
        list1.setIndniesa(String.valueOf(inincounter));
        list1.setJapanese(String.valueOf(jpcounter));
        list1.setKeroan(String.valueOf(krcounter));
        list1.setMalaysia(String.valueOf(malycounter));
        list1.setFilipino(String.valueOf(phcounter));
        list1.setPutonghua(String.valueOf(pucounter));
        list1.setRussia(String.valueOf(russiacounter));
        list1.setSpain(String.valueOf(spcounter));
        list1.setThai(String.valueOf(thaicounter));
        list1.setViet(String.valueOf(viecounter));
        conuterOfstop.setLanguageList(list1);
        return conuterOfstop;
    }

    
    

    @GetMapping("/lastestword")
    public String getword(){
        String data1 = String.join(", ", apiService.getcendata().get(0).getStafflog());
        String result = findLatestWord(data1, languageList);
        return result;
    }

    public static String findLatestWord(String text, String[] dictionary) {
        if (text == null || dictionary == null || dictionary.length == 0) {
            return null;
        }

        String latest = null;
        int maxPosition = -1;

        for (String word : dictionary) {
            if (word == null || word.isEmpty()) continue;

            int pos = text.lastIndexOf(word);
            if (pos != -1 && pos > maxPosition) {
                maxPosition = pos;
                latest = word;
            }
        }

        return latest;
    }

/*      @Scheduled(fixedRate = 50000000)
     public void shdlanguageCounter(){
        cucLanguageCounter datacen = getdatacounterCEN1();
        cucLanguageCounter datacab = getdatacounterCAB();
        cucLanguageCounter dataocp = getdatacounterOCP();

        cucLanguageCounter datatst = getdatacountertst();
        cucLanguageCounter dataair1 = getdatacounterAIR1();
        cucLanguageCounter dataTKO = getdatacounterTKO();
        languageCounterShdRepo.deleteAll();;
        List<cucLanguageCounter> c1  = List.of(datacen,datacab,dataocp,datatst,dataair1,dataTKO);
        languageCounterShdRepo.saveAll(c1);
        
        System.out.println("saved langugae data");
     }
    
    

    @Scheduled(fixedRate = 5000000)
    public void shddata() {
        List<cucCounter> cc1 = getdatacounter();
       usageRepo.deleteAll();
       usageRepo.saveAll(cc1);
       System.out.println("saved");
         
    } */
    @Scheduled(fixedRate = 5000000)
    public void getallinonelang(){
        int length = 6;
        LanguageList ll1 = new LanguageList();
        int arbicounter = 0;
        int Englishcounter = 0;
        int Keroancounter = 0;
        int PutonghuaCounter = 0;
        int JapaneseCounter = 0;
        int SpainCounter = 0;
        int GermanyCounter = 0;
        int IndiaCounter = 0;
        int RussiaCounter = 0;
        int VietCounter = 0;
        int FrenchCounter = 0;
        int IndniesaCoounter = 0;
        int FilipinoCounter = 0;
        int ThaiCounter = 0;
        int CantoneseCounter =0;
        int MalaysiaCounter = 0;
        int NetherlandsCounter =0;
        Allstation c1 = new Allstation();
        c1.setCucid("All-station");
        for(int i =0; i<length;i++){
            arbicounter = arbicounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getArbi());
            Englishcounter = Englishcounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getEnglish());
            Keroancounter = Keroancounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getKeroan());
            PutonghuaCounter = PutonghuaCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getPutonghua());
            JapaneseCounter = JapaneseCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getJapanese());
            SpainCounter = SpainCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getSpain());
            GermanyCounter = GermanyCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getGermany());
            IndiaCounter = IndiaCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getIndia());
            RussiaCounter = RussiaCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getRussia());
            VietCounter = VietCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getViet());
            FrenchCounter = FrenchCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getFrench());
            IndniesaCoounter = IndniesaCoounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getIndniesa());
            FilipinoCounter = FilipinoCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getFilipino());
            ThaiCounter = ThaiCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getThai());
            CantoneseCounter = CantoneseCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getCantonese());
            MalaysiaCounter = MalaysiaCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getMalaysia());
            NetherlandsCounter = NetherlandsCounter+Integer.valueOf(getshdlangshd().get(i).getLanguageList().getNetherlands());
        }
        ll1.setArbi(String.valueOf(arbicounter));
        ll1.setCantonese(String.valueOf(CantoneseCounter));
        ll1.setEnglish(String.valueOf(Englishcounter));
        ll1.setFilipino(String.valueOf(FilipinoCounter));
        ll1.setFrench(String.valueOf(FrenchCounter));
        ll1.setGermany(String.valueOf(GermanyCounter));
        ll1.setIndia(String.valueOf(IndiaCounter));
        ll1.setIndniesa(String.valueOf(IndniesaCoounter));
        ll1.setJapanese(String.valueOf(JapaneseCounter));
        ll1.setKeroan(String.valueOf(Keroancounter));
        ll1.setMalaysia(String.valueOf(MalaysiaCounter));
        ll1.setNetherlands(String.valueOf(NetherlandsCounter));
        ll1.setPutonghua(String.valueOf(PutonghuaCounter));
        ll1.setRussia(String.valueOf(RussiaCounter));
        ll1.setSpain(String.valueOf(SpainCounter));
        ll1.setThai(String.valueOf(ThaiCounter));
        ll1.setViet(String.valueOf(VietCounter));
        c1.setLanguageList(ll1);
        allstationRepo.deleteAll();
        allstationRepo.save(c1);
        System.out.println("saved all station lang");
    }
    @GetMapping("/getalllang")
    public Allstation getallstaqtionshd(){
        return allstationRepo.findAll().get(0);
    }

    @GetMapping("/getlangshd")
    public List<cucLanguageCounter> getshdlangshd(){
        return languageCounterShdRepo.findAll();
    }
    @GetMapping("/getusageshd")
    public List<cucCounter> getshddatausage(){
        return usageRepo.findAll();
    }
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
