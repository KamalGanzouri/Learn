package org.kganzouri.learn.config;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceConfiguration;
import jakarta.persistence.PersistenceUnitTransactionType;
import org.kganzouri.learn.entity.Employee;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class JpaConfig {

    @Bean(destroyMethod = "close", name = "trainingDB")
    public EntityManagerFactory entityManagerFactory(
            @Value("${spring.datasource.trainingDB.jdbc-url}") String url,
            @Value("${spring.datasource.trainingDB.username}") String username,
            @Value("${spring.datasource.trainingDB.password}") String password,
            @Value("${spring.datasource.trainingDB.driver-class-name}") String driver) {
        return new PersistenceConfiguration("TrainingDBUnit")
                .transactionType(PersistenceUnitTransactionType.RESOURCE_LOCAL)
                .provider("org.hibernate.jpa.HibernatePersistenceProvider")
                .managedClass(Employee.class)
                .property("jakarta.persistence.jdbc.url", url)
                .property("jakarta.persistence.jdbc.user", username)
                .property("jakarta.persistence.jdbc.password", password)
                .property("jakarta.persistence.jdbc.driver", driver)
                .property("hibernate.show_sql", "true")
                .createEntityManagerFactory();
    }
}
