package be.smals.techlibrary.deployable;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"be.smals.techlibrary"})
@EnableJpaRepositories(basePackages = "be.smals.techlibrary.repository")
@EntityScan(basePackages = "be.smals.techlibrary.repository")
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

}