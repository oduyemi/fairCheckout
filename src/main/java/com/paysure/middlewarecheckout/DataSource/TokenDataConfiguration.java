package com.paysure.middlewarecheckout.DataSource;


import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        entityManagerFactoryRef = "tokenStoreEntityManagerFactory",
        transactionManagerRef = "tokenStoreTransactionManager",
        basePackages = {"com.paysure.middlewarecheckout.repository.ids"})
public class TokenDataConfiguration {

    @Bean(name = "tokenStoreDataSourceProperties")
    @ConfigurationProperties("spring.datasource-tokenstore")
    public DataSourceProperties tokenStoreDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean(name = "tokenStoreDataSource")
    @ConfigurationProperties("spring.datasource-tokenstore.configuration")
    public DataSource tokenStoreDataSource(@Qualifier("tokenStoreDataSourceProperties") DataSourceProperties tokenStoreDataSourceProperties) {
        return tokenStoreDataSourceProperties.initializeDataSourceBuilder().type(HikariDataSource.class).build();
    }

    @Bean(name = "tokenStoreEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean tokenStoreEntityManagerFactory(
            EntityManagerFactoryBuilder tokenStoreEntityManagerFactoryBuilder, @Qualifier("tokenStoreDataSource") DataSource tokenStoreDataSource) {

        Map<String, String> primaryJpaProperties = new HashMap<>();
        primaryJpaProperties.put("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
//        primaryJpaProperties.put("hibernate.hbm2ddl.auto", "create-drop");
        primaryJpaProperties.put("hibernate.hbm2ddl.auto", "update");

        return tokenStoreEntityManagerFactoryBuilder
                .dataSource(tokenStoreDataSource)
                .packages("com.paysure.middlewarecheckout.model.ids")
                .persistenceUnit("tokenStoreDataSource")
                .properties(primaryJpaProperties)
                .build();
    }

    @Bean(name = "tokenStoreTransactionManager")
    public PlatformTransactionManager tokenStoreTransactionManager(
            @Qualifier("tokenStoreEntityManagerFactory") EntityManagerFactory tokenStoreEntityManagerFactory) {

        return new JpaTransactionManager(tokenStoreEntityManagerFactory);
    }
}
