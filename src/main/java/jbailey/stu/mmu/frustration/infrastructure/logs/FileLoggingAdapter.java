package jbailey.stu.mmu.frustration.infrastructure.logs;

// Package Imports
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// Java Imports
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileLoggingAdapter implements LoggingPort {

    private final PrintWriter writer;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final String name;

    public FileLoggingAdapter(String filePath, String name) {
        try {
            String cwd = System.getProperty("user.dir");
            String fullPath = cwd + filePath + name;

            File logFile = getFile(fullPath);

            this.writer = new PrintWriter(new FileWriter(logFile, true)); // append mode
            this.name = name;
        } catch (IOException e) {
            throw new RuntimeException("Failed to open log file: " + filePath, e);
        }
    }

    private static File getFile(String fullPath) throws IOException {
        File logFile = new File(fullPath);
        File parentDir = logFile.getParentFile();
        if (parentDir != null && !parentDir.exists() && !parentDir.mkdirs()) {
                throw new RuntimeException("Failed to create log directory: " + parentDir.getAbsolutePath());
            }


        if (!logFile.exists() && !logFile.createNewFile()) {
                throw new RuntimeException("Failed to create log file: " + logFile.getAbsolutePath());
            }

        return logFile;
    }


    private void log(String level, String message, Object... params) {
        String formatted = formatMessage(message, params);
        String timestamp = LocalDateTime.now().format(formatter);
        writer.printf("[%s] [%s] [%s] %s%n", timestamp, level, name, formatted);
        writer.flush();
    }

    @Override
    public void debug(String message, Object... params) {
        log("DEBUG", message, params);
    }

    @Override
    public void info(String message, Object... params) {
        log("INFO", message, params);
    }

    @Override
    public void warn(String message, Object... params) {
        log("WARN", message, params);
    }

    @Override
    public void error(String message, Object... params) {
        log("ERROR", message, params);
    }

    @Override
    public void state(String message, Object... params) {
        log("STATE", message, params);
    }

    @Override
    public void notify(String message, Object... params) {
        log("NOTIFY", message, params);
    }

    private String formatMessage(String message, Object... params) {
        String formatted = message;
        for (Object param : params) {
            formatted = formatted.replaceFirst("\\{}", param == null ? "null" : param.toString());
        }
        return formatted;
    }
}
