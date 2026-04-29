package org.example.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemProperties {
    @Value("${account.transfer-commission}")
    private String commission ;
    @Value("${account.default-balance}")
    private String defaultBalance;
}
