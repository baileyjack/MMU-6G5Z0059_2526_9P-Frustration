package jbailey.stu.mmu.frustration.infrastructure.json;

// Package Imports
import jbailey.stu.mmu.frustration.infrastructure.port.input.UserInputPort;
import jbailey.stu.mmu.frustration.persistence.GameSaveDAO;

// External Imports
import com.fasterxml.jackson.databind.ObjectMapper;

// Java Imports
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Save and load JSON files for game saving, reload and replay
 */
public class JsonFileHandler {

    public static List<String> listScenarioFiles(UserInputPort input, String... paths) throws IOException {
        List<String> allFiles = new ArrayList<>();
        int counter = 1;

        // Defined Scenarios
        File definedDir = new File(paths[0]);
        if (definedDir.exists() && definedDir.isDirectory()) {
            input.info("Defined Scenarios:");
            for (File file : Objects.requireNonNull(definedDir.listFiles((dir, name) -> name.endsWith(".json")))) {
                input.info(" {}. {}", counter, file.getName());
                allFiles.add(file.getAbsolutePath());
                counter++;
            }
        } else {
            input.info("No Defined Scenarios found at {}", paths[0]);
            throw new IOException();
        }

        // Random Game Saves
        File randomDir = new File(paths[1]);
        if (randomDir.exists() && randomDir.isDirectory()) {
            input.info("Random Game Saves:");
            for (File file : Objects.requireNonNull(randomDir.listFiles((dir, name) -> name.endsWith(".json")))) {
                input.info(" {}. {}", counter, file.getName());
                allFiles.add(file.getAbsolutePath());
                counter++;
            }
        } else {
            input.info("No Random Game Saves found at {}", paths[1]);
            throw new IOException();
        }

        return allFiles;
    }

    public static void SaveToFile(String filePath, GameSaveDAO save) {
        ObjectMapper mapper = new ObjectMapper();
        String cwd = System.getProperty("user.dir");
        String jsonFilePath = filePath;
        try {
            String filename = "game_" + LocalDateTime.now() + ".json";
            mapper.writeValue(new File( cwd + jsonFilePath + filename), save);
            System.out.println("Game saved to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
