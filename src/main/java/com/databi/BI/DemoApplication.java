package com.databi.BI;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan({"com.databi.BI.rfid.mapper", "com.databi.BI.equipment.mapper", "com.databi.BI.throughput.mapper", "com.databi.BI.accuracy.mapper", "com.databi.BI.fault.mapper"})
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

}
