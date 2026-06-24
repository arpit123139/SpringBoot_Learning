package com.coddingshuttle.arpit.SpringBoot;

import com.coddingshuttle.arpit.SpringBoot.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
class ApplicationTests {

	@Autowired
	private OrderService orderService;

	@Test
	void contextLoads() {
		log.info(orderService.order("eibccbtbiklkffcdivintgtckfefunuvhrrtjvdldljc"));
		  log.info( orderService.TrackOrder(123));
	}

}
