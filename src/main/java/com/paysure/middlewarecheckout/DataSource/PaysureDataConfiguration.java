package com.paysure.middlewarecheckout.DataSource;


import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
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
        entityManagerFactoryRef = "paysuredbEntityManagerFactory",
        transactionManagerRef = "paysuredbTransactionManager",
        basePackages = {"com.paysure.middlewarecheckout.repository.main"})
public class PaysureDataConfiguration {

    @Primary
    @Bean(name = "paysuredbDataSourceProperties")
    @ConfigurationProperties("spring.datasource-paysuredb")
    public DataSourceProperties paysuredbDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Primary
    @Bean(name = "paysuredbDataSource")
    @ConfigurationProperties("spring.datasource-paysuredb.configuration")
    public DataSource paysuredbDataSource(@Qualifier("paysuredbDataSourceProperties") DataSourceProperties paysuredbDataSourceProperties) {
        return paysuredbDataSourceProperties.initializeDataSourceBuilder().type(HikariDataSource.class).build();
    }

    @Primary
    @Bean(name = "paysuredbEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean paysuredbEntityManagerFactory(
            EntityManagerFactoryBuilder paysuredbEntityManagerFactoryBuilder, @Qualifier("paysuredbDataSource") DataSource paysuredbDataSource) {

        Map<String, String> primaryJpaProperties = new HashMap<>();
        primaryJpaProperties.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
//        primaryJpaProperties.put("hibernate.hbm2ddl.auto", "create-drop");
        primaryJpaProperties.put("hibernate.hbm2ddl.auto", "update");

        return paysuredbEntityManagerFactoryBuilder
                .dataSource(paysuredbDataSource)
                .packages("com.paysure.middlewarecheckout.model.main")
                .persistenceUnit("paysuredbDataSource")
                .properties(primaryJpaProperties)
                .build();
    }

    @Primary
    @Bean(name = "paysuredbTransactionManager")
    public PlatformTransactionManager paysuredbTransactionManager(
            @Qualifier("paysuredbEntityManagerFactory") EntityManagerFactory paysuredbEntityManagerFactory) {

        return new JpaTransactionManager(paysuredbEntityManagerFactory);
    }
}
