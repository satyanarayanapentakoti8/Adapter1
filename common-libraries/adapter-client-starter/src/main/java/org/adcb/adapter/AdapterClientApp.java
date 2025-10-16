package org.adcb.adapter.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * <Class Name>: AdapterClientApp
 * <Description>: [Provide a brief description of the class functionality]
 * <p>
 * Author: TP23758157
 * Created On: 9/29/2025
 * Version: 1.0
 */

@SpringBootApplication
@ComponentScan(basePackages = {
        "org.adcb.adapter.commons",
        "org.adcb.adapter.spi",
        "org.adcb.adapter.transform",
        "org.adcb.adapter.protocol.rest",
        "org.adcb.adapter.protocol.soap",
        "org.adcb.adapter.gateway"
})
public class AdapterClientApp {
    public static void main(String[] args) {
        System.out.println("Starting ADCB Adapter Gateway Service...");
        SpringApplication.run(AdapterClientApp.class, args);
        System.out.println("ADCB Adapter Gateway Service started successfully!");
    }
}