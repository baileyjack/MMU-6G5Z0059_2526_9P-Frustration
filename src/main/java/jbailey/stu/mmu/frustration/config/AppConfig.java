package jbailey.stu.mmu.frustration.config;

// Package Imports
import jbailey.stu.mmu.frustration.SimpleFrustrationApplication;
import jbailey.stu.mmu.frustration.domain.board.resolve.BoardFactoryResolver;
import jbailey.stu.mmu.frustration.domain.dice.shaker.ResolveDiceShaker;
import jbailey.stu.mmu.frustration.domain.player.PlayerCreator;
import jbailey.stu.mmu.frustration.infrastructure.console.ConsoleInputAdapter;
import jbailey.stu.mmu.frustration.infrastructure.console.ConsoleLoggingAdapter;
import jbailey.stu.mmu.frustration.infrastructure.json.JsonFilePersistenceAdapter;
import jbailey.stu.mmu.frustration.infrastructure.logs.FileLoggingAdapter;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;
import jbailey.stu.mmu.frustration.infrastructure.port.persistence.PersistencePort;
import jbailey.stu.mmu.frustration.infrastructure.port.input.UserInputPort;

// External Imports
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Java Imports
import java.time.LocalDateTime;

/**
 * Configuration class for the Frustration Application's Spring Boot implementation
 */
@Configuration
public class AppConfig {

    @Value("${frustration.logging.type:console}")
    private String loggingType;

    @Value("${frustration.logging.path:src/main/resources/logs}")
    private String loggingPath;

    /**
     * Configures the LoggingPort to be used in the Application based on application.yaml setting - Can be 'file' or 'console'
     * @return the chosen LoggerAdapter
     */
    @Bean
    public LoggingPort loggerPort() {
        if ("file".equalsIgnoreCase(loggingType)) {
            return new FileLoggingAdapter(loggingPath, LocalDateTime.now() + "-log");
        } else {
            return new ConsoleLoggingAdapter(SimpleFrustrationApplication.class);
        }
    }

    /**
     * Configures the PersistencePort to be used in the Application. This is a hard-coded configuration value. JSON File persistence is the only available persistence ports.
     * @return a PersistenceAdapter with an output path to store data at
     */
    @Bean
    public PersistencePort persistencePort() {
        return new JsonFilePersistenceAdapter("src/main/resources/saves");
    }

    /**
     * Configures the UserInputPort to be used in the Application. This is a hard-coded configuration value. Console input is the only available input port.
     * @return an InputAdapter for user data entry
     */
    @Bean
    public UserInputPort userInputPort() {
        return new ConsoleInputAdapter();
    }

    @Bean
    public BoardFactoryResolver resolveBoardFactory(LoggingPort loggingPort) {
        return new BoardFactoryResolver(loggingPort);
    }

    @Bean
    public ResolveDiceShaker resolveDiceShaker(LoggingPort loggingPort) {
        return new ResolveDiceShaker(loggingPort);
    }

    @Bean
    public PlayerCreator playerCreator(LoggingPort loggingPort) {
        return new PlayerCreator(loggingPort);
    }
}
