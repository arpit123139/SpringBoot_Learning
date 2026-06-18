package com.coddingshuttle.arpit.SpringBoot.services.impl;

import com.coddingshuttle.arpit.SpringBoot.services.DataService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class DataServiceImpl_1 implements DataService {
    @Override
    public void printMsg() {
        System.out.println("Prod Data");
    }
}
