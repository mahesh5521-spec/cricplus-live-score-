package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(Main.class);

        Map<String, Object> props = new HashMap<>();
        props.put("server.port", "8080");
        props.put("spring.datasource.url", "jdbc:mysql://localhost:3306/cricplus_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true");
        props.put("spring.datasource.username", "cricuser");
        props.put("spring.datasource.password", "Cric@123");

        props.put("spring.datasource.driver-class-name", "com.mysql.cj.jdbc.Driver");
        props.put("spring.jpa.hibernate.ddl-auto", "update");
        props.put("spring.jpa.show-sql", "true");
        props.put("spring.jpa.properties.hibernate.dialect", "org.hibernate.dialect.MySQLDialect");

        app.setDefaultProperties(props);
        app.run(args);
    }
}
