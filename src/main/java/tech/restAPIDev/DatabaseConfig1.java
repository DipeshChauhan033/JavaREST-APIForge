package tech.restAPIDev;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import jakarta.persistence.EntityManagerFactory;

import org.springframework.boot.jpa.EntityManagerFactoryBuilder;

@Configuration
@EnableJpaRepositories(basePackages = "tech.restAPIDev.repository.db1",entityManagerFactoryRef = "entityManagerFactory1",transactionManagerRef = "transactionManager1")
public class DatabaseConfig1 {
	
	@Primary
	@Bean
	@ConfigurationProperties(prefix = "spring.datasource.db1")
	public DataSource datasource1() {
		return DataSourceBuilder.create().build();
	}
	
	@Primary
	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory1(EntityManagerFactoryBuilder builder) {
		return builder.dataSource(datasource1()).packages("tech.restAPIDeV.entity.db1").persistenceUnit("db1").build();
	}
	
	@Primary
    @Bean
    public PlatformTransactionManager transactionManager1(@Qualifier("entityManagerFactory1") EntityManagerFactory emf) {

        return new JpaTransactionManager(emf);
    }
}		
