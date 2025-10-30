package jbailey.stu.mmu.frustration;

import jbailey.stu.mmu.frustration.application.engine.GameEngine;
import jbailey.stu.mmu.frustration.core.dice.DoubleDice;
import jbailey.stu.mmu.frustration.core.model.Board;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class FrustrationApplication {

    public static void main(String[] args) {
        SpringApplication.run(FrustrationApplication.class, args);

        // Manual wiring: pure Java
        Board board = new Board(18, 3);
        DoubleDice dice = new DoubleDice();
        List<String> players = List.of("Red", "Blue");

        GameEngine engine = new GameEngine(board, dice, players);
        engine.playGame();
    }
}
