package jbailey.stu.mmu.frustration.integration;

import jbailey.stu.mmu.frustration.domain.board.resolve.ResolveBoardFactory;
import jbailey.stu.mmu.frustration.domain.dice.shaker.ResolveDiceShaker;
import jbailey.stu.mmu.frustration.domain.player.PlayerCreator;
import jbailey.stu.mmu.frustration.infrastructure.console.ConsoleLoggerAdapter;
import jbailey.stu.mmu.frustration.infrastructure.console.Inputter;
import jbailey.stu.mmu.frustration.infrastructure.json.JsonFilePersistenceAdapter;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;
import jbailey.stu.mmu.frustration.infrastructure.port.PersistencePort;
import jbailey.stu.mmu.frustration.service.replay.ReplayScenarioRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RunDefinedScenarioTests {

    private static final String savesLocation = "src/test/resources/saves/";
    private ReplayScenarioRunner replayScenarioRunner;

    @BeforeEach
    void setUp() {
        LoggerPort logger = new ConsoleLoggerAdapter(this.getClass());
        PersistencePort persistence = new JsonFilePersistenceAdapter(savesLocation);
        ResolveBoardFactory resolveBoardFactory = new ResolveBoardFactory(logger);
        ResolveDiceShaker resolveDiceShaker = new ResolveDiceShaker(logger);
        PlayerCreator playerCreator = new PlayerCreator(logger);

        replayScenarioRunner = new ReplayScenarioRunner(persistence, logger, resolveBoardFactory, resolveDiceShaker, playerCreator);
    }

    @Test
    void testBasicScenario1a() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Basic Game Scenario 1");
        replayScenarioRunner.runScenario(savesLocation + "basic-1a.json");
        Thread.sleep(1000);
    }

    @Test
    void testBasicScenario1b() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Basic Game Scenario 1 (Another Example)");
        replayScenarioRunner.runScenario(savesLocation + "basic-1b.json");
        Thread.sleep(1000);
    }

    @Test
    void testBasicScenario2() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Basic Game Scenario 2");
        replayScenarioRunner.runScenario(savesLocation + "basic-2.json");
        Thread.sleep(1000);
    }

    @Test
    void testBasicScenario3() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Basic Game Scenario 3");
        replayScenarioRunner.runScenario(savesLocation + "basic-3.json");
        Thread.sleep(1000);
    }

    @Test
    void testSingleDieVariation() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Variations: Basic Game Rule, Single Die");
        replayScenarioRunner.runScenario(savesLocation + "singledie-1.json");
        Thread.sleep(1000);
    }

    @Test
    void testOvershootVariation() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Variations: Player Must Land Exactly on the End Position to Win");
        replayScenarioRunner.runScenario(savesLocation + "overshoot-1.json");
        Thread.sleep(1000);
    }

    @Test
    void testHitVariation() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Variations: Player Stays in Place on Hit");
        replayScenarioRunner.runScenario(savesLocation + "hit-1.json");
        Thread.sleep(1000);
    }

    @Test
    void testLargeBoardScenario() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Advanced Features: Large Board, 4 Players");
        replayScenarioRunner.runScenario(savesLocation + "largeboard-1.json");
        Thread.sleep(1000);
    }

    @Test
    void testLargeBoardHitOvershootScenario() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: Advanced Features: Large Board, 4 Players, Variations: Player Stays in Place on Hit, Player Must Land Exactly on the End Position to Win");
        replayScenarioRunner.runScenario(savesLocation + "largeboard-hit-overshoot-1.json");
        Thread.sleep(1000);
    }

    @Test
    void testStateMachineScenario() throws InterruptedException {
        Inputter.getLogger().info("Starting Game: State Machine Implementation (basic 1 + Extra Rolls)");
        replayScenarioRunner.runScenario(savesLocation + "statemachine-1.json");
        Thread.sleep(1000);
    }
}
