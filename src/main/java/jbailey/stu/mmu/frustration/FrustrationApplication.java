//package jbailey.stu.mmu.frustration;
//
//import jbailey.stu.mmu.frustration.application.config.FrustrationConfig;
//import jbailey.stu.mmu.frustration.application.engine.GameEngine;
//import jbailey.stu.mmu.frustration.core.dice.shaler.DiceShaker;
//import jbailey.stu.mmu.frustration.core.board.Board;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.context.properties.EnableConfigurationProperties;
//
//import java.util.List;
//
//@SpringBootApplication
//@EnableConfigurationProperties(FrustrationConfig.class)
//public class FrustrationApplication {
//
//    public static void main(String[] args) {
//        var context = SpringApplication.run(FrustrationApplication.class, args);
//        var config = context.getBean(FrustrationConfig.class);
//
//        var scenario = config.getScenarios().get("simpleFrustration");
//
//        Board board = new Board(scenario.getBoard().getSize(), scenario.getBoard().getTail());
//        DiceShaker diceShaker = new DiceShaker(scenario.getDice().getCount(), scenario.getDice().getSides());
//        List<String> players = scenario.getPlayers();
//
//        GameEngine engine = new GameEngine(board, diceShaker, players);
//        engine.playGame();
//    }
//}
