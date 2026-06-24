package com.coddingshuttle.arpit.SpringBoot.service;

import org.springframework.stereotype.Service;

public interface OrderService {


    public String order(String msg);

    public String TrackOrder(Integer orderId);
}
