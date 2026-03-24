package com.example.batteryui.batteryui.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.batteryui.batteryui.model.batterymodel;
import com.example.batteryui.batteryui.model.batteryshd;
import com.example.batteryui.batteryui.model.cucModel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

@Service
public class batteryapi {

    @Autowired
    private RestTemplate restTemplate;
    private static final String URL2 = "https://battery-573965582201.asia-east1.run.app/batterystatus";
    private static final String TST1 = "https://cenetscab-573965582201.asia-east1.run.app/ets1";
    private static final String TST3 = "https://cenetscab-573965582201.asia-east1.run.app/ets3";

    private static final String CEN1 = "https://cenetscab-573965582201.asia-east1.run.app/cen1";
    private static final String CEN3 = "https://cenetscab-573965582201.asia-east1.run.app/cen3";

    private static final String CAB1 = "https://cenetscab-573965582201.asia-east1.run.app/cab1";
    private static final String CAB3 = "https://cenetscab-573965582201.asia-east1.run.app/cab3";

    private static final String AIR1 = "https://hokairocp-573965582201.asia-east1.run.app/getair1";
    private static final String OCP1 = "https://hokairocp-573965582201.asia-east1.run.app/ocp1";
    private static final String OCP3 = "https://hokairocp-573965582201.asia-east1.run.app/ocp3";

    private static final String SHDurl = "https://batteryshd-573965582201.asia-east1.run.app/findshd";

    private static final int RETRY_INTERVAL = 20000; // 20 seconds
    public List<batterymodel> data2() {
        
        while (true) { // Infinite loop for retries
            try {
                batterymodel[] t1 = restTemplate.getForObject(URL2, batterymodel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    public List<batteryshd> datashd() {
        
        while (true) { // Infinite loop for retries
            try {
                batteryshd[] t1 = restTemplate.getForObject(SHDurl, batteryshd[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }

    public List<cucModel> gettstdata() {
        
        while (true) { // Infinite loop for retries
            try {
                cucModel[] t1 = restTemplate.getForObject(TST1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    public List<cucModel> getcabdata() {
        
        while (true) { // Infinite loop for retries
            try {
                cucModel[] t1 = restTemplate.getForObject(CAB1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    public List<cucModel> getcendata() {
        
        while (true) { // Infinite loop for retries
            try {
                cucModel[] t1 = restTemplate.getForObject(CEN1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    public List<cucModel> getairdata() {
        
        while (true) { // Infinite loop for retries
            try {
                cucModel[] t1 = restTemplate.getForObject(AIR1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    public List<cucModel> getocpdata() {
        
        while (true) { // Infinite loop for retries
            try {
                cucModel[] t1 = restTemplate.getForObject(OCP1, cucModel[].class);
                return Arrays.asList(t1);
            } catch (Exception e) {
                System.err.println("Failed to retrieve data: " + e.getMessage());

                try {
                    Thread.sleep(RETRY_INTERVAL);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                    throw new RuntimeException("Thread was interrupted while waiting to retry.", ie);
                }
            }
        }
    }
    
    
}
