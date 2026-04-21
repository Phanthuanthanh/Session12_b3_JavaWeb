package com.example.b3;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HospitalConfig {

    @Value("Bệnh viện Đa khoa Quốc tế")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    @PostConstruct
    public void printHospitalConfig() {
        System.out.println("Hospital name: " + hospitalName);
        System.out.println("Hospital hotline: " + hospitalHotline);
    }
}

