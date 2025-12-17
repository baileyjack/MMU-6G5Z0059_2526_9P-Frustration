package jbailey.stu.mmu.frustration.service;

// Package Imports
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;
import jbailey.stu.mmu.frustration.infrastructure.port.input.UserInputPort;
import jbailey.stu.mmu.frustration.infrastructure.port.persistence.PersistencePort;
import jbailey.stu.mmu.frustration.infrastructure.json.JsonFileHandler;
import jbailey.stu.mmu.frustration.service.random.RandomScenarioRunnerImpl;
import jbailey.stu.mmu.frustration.service.replay.ReplayableScenarioRunnerImpl;

// External Imports
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Java Imports
import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScenarioSelectionService {

    private final PersistencePort persistence;
    private final LoggingPort logger;
    private final UserInputPort input;
    private final RandomScenarioRunnerImpl randomScenarioRunner;
    private final ReplayableScenarioRunnerImpl replayableScenarioRunner;

    public void run() throws IOException {
        String choice = input.input("Run a Random Game (1) or a Defined Scenario (2)? ");
        int selection = Integer.parseInt(choice);

        if (selection == 2) {
            List<String> scenarios = JsonFileHandler.listScenarioFiles(
                    input,
                    "src/test/resources/saves",
                    "src/main/resources/saves"
            );

            input.info("Choose a save game to run (enter number):");
            int scenarioChoice = Integer.parseInt(input.input(""));

            if (scenarioChoice < 1 || scenarioChoice > scenarios.size()) {
                input.info("Invalid selection: {}. Must be between 1 and {}", scenarioChoice, scenarios.size());
                throw new IOException("Invalid selection.");
            } else {
                String chosenFile = scenarios.get(scenarioChoice - 1);
                input.info("Chosen file: {}", chosenFile);
                replayableScenarioRunner.runScenario(chosenFile);
            }
        } else {
            randomScenarioRunner.runScenario();
        }
    }
}
