package hiber.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


@Configuration
@PropertySource("classpath:db.properties")
@EnableTransactionManagement
@ComponentScan(value = "hiber")
public class HibernateConfig {

   private final String HIBERNATE_PROPERTIES = "hibernate.properties";
   private final String MODEL_PACKAGE = "hiber.model";

   @Value("${db.driver}")
   private String driver;

   @Value("${db.url}")
   private String url;

   @Value("${db.username}")
   private String username;

   @Value("${db.password}")
   private String password;


   @Bean
   public DataSource getDataSource() {
      DriverManagerDataSource dataSource = new DriverManagerDataSource(url, username, password);
      dataSource.setDriverClassName(driver);
      return dataSource;
   }

   public Properties getHibernateProperties() {
      Properties properties = new Properties();
      try (InputStream resource = HibernateConfig.class.getClassLoader().getResourceAsStream(HIBERNATE_PROPERTIES)) {
         properties.load(resource);
      } catch (IOException e) {
         throw new RuntimeException(e);
      }
      return properties;
   }

   @Bean
   public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
      LocalContainerEntityManagerFactoryBean entityManagerFactory = new LocalContainerEntityManagerFactoryBean();
      entityManagerFactory.setDataSource(getDataSource());
      entityManagerFactory.setPackagesToScan(MODEL_PACKAGE);
      entityManagerFactory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
      entityManagerFactory.setJpaProperties(getHibernateProperties());
      return entityManagerFactory;
   }

   @Bean
   PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
      return new JpaTransactionManager(entityManagerFactory);
   }
}
