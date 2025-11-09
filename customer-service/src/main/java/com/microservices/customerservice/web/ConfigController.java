package com.microservices.customerservice.web;

import com.microservices.customerservice.config.GlobalConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/config")
@RefreshScope
public class ConfigController {
    @Autowired
    GlobalConfig globalConfig;
    @GetMapping("/global")
    public String getConfig(){
        return globalConfig.getG1()+" "+globalConfig.getG2();


    }

    @Value("${customer.params.c1}")
    int c1;
    @Value("${customer.params.c2}")
    int c2;
    @GetMapping("/customer")
    public String getDefParams()
    {
        return "c1 = " + c1 + " c2 = " + c2;
    }
}
