package jbailey.stu.mmu.frustration.integration;

import jbailey.stu.mmu.frustration.domain.board.resolve.BoardFactoryResolver;
import jbailey.stu.mmu.frustration.domain.dice.shaker.ResolveDiceShaker;
import jbailey.stu.mmu.frustration.domain.player.PlayerCreator;
import jbailey.stu.mmu.frustration.infrastructure.console.ConsoleLoggingAdapter;
import jbailey.stu.mmu.frustration.infrastructure.console.Inputter;
import jbailey.stu.mmu.frustration.infrastructure.json.JsonFilePersistenceAdapter;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;
import jbailey.stu.mmu.frustration.infrastructure.port.persistence.PersistencePort;
import jbailey.stu.mmu.frustration.service.replay.ReplayableScenarioRunnerImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RunDefinedScenarioTests {

    private static final String savesLocation = "src/test/resources/saves/";
    private ReplayableScenarioRunnerImpl replayableScenarioRunner;

    @BeforeEach
    void setUp() {
        LoggingPort logger = new ConsoleLoggingAdapter(this.getClass());
        PersistencePort persistence = new JsonFilePersistenceAdapter(savesLocation);
        BoardFactoryResolver boardFactoryResolver = new BoardFactoryResolver(logger);
        ResolveDiceShaker resolveDiceShaker = new ResolveDiceShaker(logger);
        PlayerCreator playerCreator = new PlayerCreator(logger);

        replayableScenarioRunner = new ReplayableScenarioRunnerImpl(persistence, logger, boardFactoryResolver, resolveDiceShaker, playerCreator);
    }

    @Test
    void testBasicScenario1a() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Basic Game Scenario 1");
        replayableScenarioRunner.runScenario(savesLocation + "basic-1a.json");
        Thread.sleep(1000);
    }

    @Test
    void testBasicScenario1b() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Basic Game Scenario 1 (Another Example)");
        replayableScenarioRunner.runScenario(savesLocation + "basic-1b.json");
        Thread.sleep(1000);
    }

    @Test
    void testBasicScenario2() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Basic Game Scenario 2");
        replayableScenarioRunner.runScenario(savesLocation + "basic-2.json");
        Thread.sleep(1000);
    }

    @Test
    void testBasicScenario3() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Basic Game Scenario 3");
        replayableScenarioRunner.runScenario(savesLocation + "basic-3.json");
        Thread.sleep(1000);
    }

    @Test
    void testSingleDieVariation() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Variations: Basic Game Rule, Single Die");
        replayableScenarioRunner.runScenario(savesLocation + "singledie-1.json");
        Thread.sleep(1000);
    }

    @Test
    void testOvershootVariation() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Variations: Player Must Land Exactly on the End Position to Win");
        replayableScenarioRunner.runScenario(savesLocation + "overshoot-1.json");
        Thread.sleep(1000);
    }

    @Test
    void testHitVariation() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Variations: Player Stays in Place on Hit");
        replayableScenarioRunner.runScenario(savesLocation + "hit-1.json");
        Thread.sleep(1000);
    }

    @Test
    void testLargeBoardScenario() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Advanced Features: Large Board, 4 Players");
        replayableScenarioRunner.runScenario(savesLocation + "largeboard-1.json");
        Thread.sleep(1000);
    }

    @Test
    void testLargeBoardHitOvershootScenario() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Advanced Features: Large Board, 4 Players, Variations: Player Stays in Place on Hit, Player Must Land Exactly on the End Position to Win");
        replayableScenarioRunner.runScenario(savesLocation + "largeboard-hit-overshoot-1.json");
        Thread.sleep(1000);
    }

    @Test
    void testStateMachineScenario() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: State Machine Implementation (basic 1 + Extra Rolls)");
        replayableScenarioRunner.runScenario(savesLocation + "statemachine-1.json");
        Thread.sleep(1000);
    }
}
