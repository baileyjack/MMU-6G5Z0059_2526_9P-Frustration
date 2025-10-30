package jbailey.stu.mmu.frustration;

import jbailey.stu.mmu.frustration.application.engine.GameEngine;
import jbailey.stu.mmu.frustration.core.model.Board;
import jbailey.stu.mmu.frustration.service.GameService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final GameService gameService;

    public StartupRunner(GameService gameService) {
        this.gameService = gameService;
    }

    @Override
    public void run(String... args) {
        gameService.playGame();
    }
}