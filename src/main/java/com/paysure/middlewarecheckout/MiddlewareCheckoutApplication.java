package com.paysure.middlewarecheckout;

import com.paysure.middlewarecheckout.logic.service.impl.CheckoutServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.autoconfigure.validation.ValidationAutoConfiguration;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.EnableAsync;


import org.apache.catalina.connector.Connector;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

import static com.paysure.middlewarecheckout.logic.common.Helper.GenerateRsaKeys;

//@SpringBootApplication(exclude = {
//		LiquibaseAutoConfiguration.class,
//		DataSourceAutoConfiguration.class,
//		ValidationAutoConfiguration.class,
//		HibernateJpaAutoConfiguration.class,
//		JpaRepositoriesAutoConfiguration.class,
//		DataSourceTransactionManagerAutoConfiguration.class
//})
@SpringBootApplication()
@EnableAsync
@EnableScheduling
//@CrossOrigin(origins = "*", allowedHeaders = "*")
public class MiddlewareCheckoutApplication {

//	@Bean
//	public WebServerFactoryCustomizer<TomcatServletWebServerFactory> cookieProcessorCustomizer() {
//		return (TomcatServletWebServerFactory factory) -> {
//			// also listen on http
//			final Connector connector = new Connector();
//			connector.setPort(httpPort);
//			factory.addAdditionalTomcatConnectors(connector);
//		};
//	}
//
//	@Value("${http.port}")
	
//	private int httpPort;

	public static void main(String[] args) throws NoSuchAlgorithmException, IOException, NoSuchProviderException {
		SpringApplication.run(MiddlewareCheckoutApplication.class, args);
//		GenerateRsaKeys();
	}

	@Bean
	CommandLineRunner showPort(Environment environment) {
		return args -> {
			String port = environment.getProperty("local.server.port");
			System.out.println("Application is running on port: " + port);
		};
	}


}
