package com.example.chartproject.demochartproject.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.chartproject.demochartproject.model.cucModel;

@Service
public class apiService {
    @Autowired
    private RestTemplate restTemplate;
    
    private static final String TST1 = "https://cenetscab-573965582201.asia-east1.run.app/ets1";
    
    private static final String TKO1 = "https://tko-573965582201.asia-east1.run.app/gettkodata1";
                
    private static final String CEN1 = "https://cenetscab-573965582201.asia-east1.run.app/cen1";
    

    private static final String CAB1 = "https://cenetscab-573965582201.asia-east1.run.app/cab1";
    

    private static final String AIR1 = "https://hokairocp-573965582201.asia-east1.run.app/getair1";

    private static final String OCP1 = "https://hokairocp-573965582201.asia-east1.run.app/ocp1";
    
    private static final int RETRY_INTERVAL = 20000;

    public List<cucModel> gettkodata() {
        
        while (true) { 
            try {
                cucModel[] t1 = restTemplate.getForObject(TKO1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); 
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    public List<cucModel> getCAB1data() {
        
        while (true) { 
            try {
                cucModel[] t1 = restTemplate.getForObject(CAB1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); 
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    public List<cucModel> getcendata() {
        
        while (true) { 
            try {
                cucModel[] t1 = restTemplate.getForObject(CEN1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); 
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    public List<cucModel> gettstdata() {
        
        while (true) { 
            try {
                cucModel[] t1 = restTemplate.getForObject(TST1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); 
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    public List<cucModel> getAIR1data() {
        
        while (true) { 
            try {
                cucModel[] t1 = restTemplate.getForObject(AIR1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); 
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    public List<cucModel> getOCP1data() {
        
        while (true) { 
            try {
                cucModel[] t1 = restTemplate.getForObject(OCP1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); 
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    
}
