package com.milkflow.gateway_service.filter;


import org.springframework.cloud.gateway.filter.factory.SpringCloudCircuitBreakerFilterFactory;
import org.springframework.stereotype.Component;

@Component
public class GatewayCircuitBreakerFilter {

    private final SpringCloudCircuitBreakerFilterFactory factory;

    public GatewayCircuitBreakerFilter(SpringCloudCircuitBreakerFilterFactory factory) {
        this.factory = factory;
    }
}
