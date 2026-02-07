package com.mail_service.mail_service.config;

import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.ConfigurableWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TomcatMultipartConfig {

    @Bean
    public WebServerFactoryCustomizer<TomcatServletWebServerFactory> webServerFactoryCustomizer() {

        return factory -> {
            factory.addConnectorCustomizers(connector -> {
                connector.setMaxPostSize(50 * 1024 * 1024); // 50 MB
                connector.setMaxSavePostSize(50 * 1024 * 1024); // 50 MB
                connector.setMaxParameterCount(100);
            });
        };
    }

}
