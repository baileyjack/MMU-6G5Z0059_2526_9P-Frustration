package jbailey.stu.mmu.frustration.config;

// Package Imports
import jbailey.stu.mmu.frustration.FrustrationApplication;
import jbailey.stu.mmu.frustration.domain.board.resolve.ResolveBoardFactory;
import jbailey.stu.mmu.frustration.domain.dice.shaker.ResolveDiceShaker;
import jbailey.stu.mmu.frustration.domain.player.PlayerCreator;
import jbailey.stu.mmu.frustration.infrastructure.console.ConsoleInputAdapter;
import jbailey.stu.mmu.frustration.infrastructure.console.ConsoleLoggerAdapter;
import jbailey.stu.mmu.frustration.infrastructure.json.JsonFilePersistenceAdapter;
import jbailey.stu.mmu.frustration.infrastructure.logs.FileLoggerAdapter;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;
import jbailey.stu.mmu.frustration.infrastructure.port.PersistencePort;
import jbailey.stu.mmu.frustration.infrastructure.port.UserInputPort;

// External Imports
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Java Imports
import java.time.LocalDateTime;

@Configuration
public class AppConfig {

    @Value("${frustration.logging.type:console}")
    private String loggingType;

    @Value("${frustration.logging.path:src/main/resources/logs}")
    private String loggingPath;

    @Bean
    public LoggerPort loggerPort() {
        if ("file".equalsIgnoreCase(loggingType)) {
            return new FileLoggerAdapter(loggingPath, LocalDateTime.now() + "-log");
        } else {
            return new ConsoleLoggerAdapter(FrustrationApplication.class);
        }
    }

    @Bean
    public PersistencePort persistencePort() {
        return new JsonFilePersistenceAdapter("src/main/resources/saves");
    }

    @Bean
    public UserInputPort userInputPort() {
        return new ConsoleInputAdapter();
    }

    @Bean
    public ResolveBoardFactory resolveBoardFactory(LoggerPort loggerPort) {
        return new ResolveBoardFactory(loggerPort);
    }

    @Bean
    public ResolveDiceShaker resolveDiceShaker(LoggerPort loggerPort) {
        return new ResolveDiceShaker(loggerPort);
    }

    @Bean
    public PlayerCreator playerCreator(LoggerPort loggerPort) {
        return new PlayerCreator(loggerPort);
    }
}
