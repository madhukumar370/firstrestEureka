package com.tcs.boot;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringCloudConfiguration {

    private final EurekaClientApplication eurekaClientApplication;


    SpringCloudConfiguration(EurekaClientApplication eurekaClientApplication) {
        this.eurekaClientApplication = eurekaClientApplication;
    }
	
	
	@Bean
	RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
		return


				builder
				.routes()
				.route("Firstrest",r->r.path("/loan/api/v1.0/**")
			    .filters(f->f.addResponseHeader("X-Response-Header","EurekaClient"))
			    .uri("http://localhost:9999")) //url of the micro services
			    .build();

	
 
	}
	

}
