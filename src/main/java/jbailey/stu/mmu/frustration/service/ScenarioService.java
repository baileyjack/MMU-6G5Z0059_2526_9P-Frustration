package jbailey.stu.mmu.frustration.service;

// Package Imports
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;
import jbailey.stu.mmu.frustration.infrastructure.port.UserInputPort;
import jbailey.stu.mmu.frustration.infrastructure.port.PersistencePort;
import jbailey.stu.mmu.frustration.infrastructure.json.JsonFileHandler;
import jbailey.stu.mmu.frustration.service.random.RandomScenarioRunner;
import jbailey.stu.mmu.frustration.service.replay.ReplayScenarioRunner;

// External Imports
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Java Imports
import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScenarioService {

    private final PersistencePort persistence;
    private final LoggerPort logger;
    private final UserInputPort input;
    private final RandomScenarioRunner randomScenarioRunner;
    private final ReplayScenarioRunner replayScenarioRunner;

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
                replayScenarioRunner.runScenario(chosenFile);
            }
        } else {
            randomScenarioRunner.runScenario();
        }
    }
}
