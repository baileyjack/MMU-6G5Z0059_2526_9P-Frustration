package jbailey.stu.mmu.frustration;

import jbailey.stu.mmu.frustration.service.ScenarioService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.io.IOException;

@SpringBootApplication
public class FrustrationApplication {
    public static void main(String[] args) {
        SpringApplication.run(FrustrationApplication.class, args);
    }

    @Bean
    public CommandLineRunner runScenario(ScenarioService scenarioService) {
        return args -> {
            try {
                scenarioService.run();
            } catch (IOException e) {
                e.printStackTrace();
            }
        };
    }
}