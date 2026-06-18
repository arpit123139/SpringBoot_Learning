package com.coddingshuttle.arpit.SpringBoot.services.impl;

import com.coddingshuttle.arpit.SpringBoot.services.DataService;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DataServiceImpl implements DataService {
    @Override
    public void printMsg() {
        System.out.println("Dev Data");
    }
}
