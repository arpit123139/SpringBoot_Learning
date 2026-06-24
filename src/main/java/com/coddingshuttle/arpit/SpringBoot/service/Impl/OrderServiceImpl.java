package com.coddingshuttle.arpit.SpringBoot.service.Impl;

import com.coddingshuttle.arpit.SpringBoot.service.OrderService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Override
    public String order(String msg) {
//        log.info("ORDER METHOD!!!!!!!!!!!!!!!!!!!!!");
        return "Order Method Executed";
    }

    @Override
    public String TrackOrder(Integer orderId) {

//        log.info(" TRACK ORDER METHOD!!!!!!!!!!!!!!!!!!!!!1");
        return "Tracking Order with orderId " +orderId;
    }
}
