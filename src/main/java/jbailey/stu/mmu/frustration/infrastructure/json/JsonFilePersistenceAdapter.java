package jbailey.stu.mmu.frustration.infrastructure.json;

// Package Imports
import jbailey.stu.mmu.frustration.infrastructure.port.persistence.PersistencePort;
import jbailey.stu.mmu.frustration.persistence.GameSaveDAO;

// External Imports
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

// Java Imports
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

@Component
@Primary
public class JsonFilePersistenceAdapter implements PersistencePort {
    private final ObjectMapper mapper = new ObjectMapper();
    private final String basePath;

    public JsonFilePersistenceAdapter(@Value("${frustration.persistence.path}") String basePath) {
        this.basePath = basePath;
    }

    @Override
    public void saveGame(GameSaveDAO save) {
        try {
            String filename = basePath + "/game_" + LocalDateTime.now() + ".json";
            mapper.writeValue(new File(filename), save);
            System.out.println("Game saved to " + filename);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save game", e);
        }
    }

    @Override
    public GameSaveDAO loadGame(String identifier) {
        try {
            return mapper.readValue(new File(identifier), GameSaveDAO.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load game", e);
        }
    }
}
