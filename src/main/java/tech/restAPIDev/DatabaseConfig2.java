package tech.restAPIDev;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableJpaRepositories(basePackages = "tech.restAPIDev.repository.db2",entityManagerFactoryRef = "entityManagerFactory2",transactionManagerRef = "transactionManager2")
public class DatabaseConfig2 {
	@Bean
    @ConfigurationProperties(prefix = "spring.datasource.db2")
    public DataSource dataSource2() {
        return DataSourceBuilder.create().build();
    }
	
	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory2(EntityManagerFactoryBuilder builder) {
		return builder.dataSource(dataSource2()).packages("tech.restAPIDev.entity.db2").persistenceUnit("db2").build();
	}
	
	@Bean
	public PlatformTransactionManager transactionManager2(@Qualifier("entityManagerFactory2") EntityManagerFactory emf) {
		return new JpaTransactionManager(emf);
	}
	 
	 
	 
}
