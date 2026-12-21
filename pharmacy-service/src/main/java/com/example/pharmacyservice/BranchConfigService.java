package com.example.pharmacyservice;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@Getter
public class BranchConfigService implements CommandLineRunner {
    @Value("${app.branch-name}")
    private String branchName;

    @Value("${app.hotline}")
    private String hotline;

    @Value("${spring.datasource.url")
    private String datasourceUrl;

    @Override
    public void run(String... args) {
        log.info("Branch: {} | Hotline: {} | DB: {}", branchName, hotline, datasourceUrl);
    }
}
