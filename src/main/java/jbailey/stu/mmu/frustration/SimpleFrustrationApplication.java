package jbailey.stu.mmu.frustration;

import jbailey.stu.mmu.frustration.service.ScenarioSelectionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.io.IOException;

@SpringBootApplication
public class SimpleFrustrationApplication {
    public static void main(String[] args) {
        SpringApplication.run(SimpleFrustrationApplication.class, args);
    }

    @Bean
    public CommandLineRunner runScenario(ScenarioSelectionService scenarioSelectionService) {
        return args -> {
            try {
                scenarioSelectionService.run();
            } catch (IOException e) {
                e.printStackTrace();
            }
        };
    }
}