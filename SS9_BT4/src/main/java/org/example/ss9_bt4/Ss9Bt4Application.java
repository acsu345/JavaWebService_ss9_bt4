package org.example.ss9_bt4;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ss9Bt4Application {
    private static final Logger logger = LoggerFactory.getLogger(Ss9Bt4Application.class);

    public static void main(String[] args) {
        SpringApplication.run(Ss9Bt4Application.class, args);
        logger.debug("Đây là log mức DEBUG - Chỉ thấy ở môi trường DEV");
        logger.info("Đây là log mức INFO - Thấy ở cả DEV và PROD");
    }

}
