package com.vgbhfive.v_rule.core;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/11/29 23:47
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EnableAsync
@EnableScheduling
//@MapperScan("com.vgbhfive.v_rule.mapper")
public class VRuleCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(VRuleCoreApplication.class, args);
    }

}
