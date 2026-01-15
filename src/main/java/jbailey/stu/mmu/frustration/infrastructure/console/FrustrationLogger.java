package jbailey.stu.mmu.frustration.infrastructure.console;

// Package Imports
import jbailey.stu.mmu.frustration.infrastructure.logs.LoggingLevel;

// External Imports
import lombok.Getter;

// Java imports
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * FrustratioinLogger provides lightweight logging without external dependencies.
 * Parameter substitution (like SLF4J)
 * Configurable and new log levels depending on what we fancy on the day
 * Uses System.out.println for output so we don't depend on any magical stuff
 */
public class FrustrationLogger {

    private final String name;
    private LoggingLevel currentLevel = LoggingLevel.INFO;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    @Getter
    private Scanner scanner = new Scanner(System.in);

    public FrustrationLogger(Class<?> cl) {
        this.name = cl.getSimpleName();
    }

    public void setLevel(LoggingLevel level) {
        this.currentLevel = level;
    }

    public void log(LoggingLevel level, String message, Object... params) {
        if (level.ordinal() >= currentLevel.ordinal()) {
            String formatted = formatMessage(message, params);
            String timestamp = LocalDateTime.now().format(formatter);
            System.out.println("[" + timestamp + "] [" + level + "] [" + name + "] " + formatted);
        }
    }

    public void debug(String message, Object... params) {
        log(LoggingLevel.DEBUG, ConsoleColor.BLUE + message + ConsoleColor.RESET, params);
    }

    public void notify(String message, Object... params) {
        log(LoggingLevel.NOTIFY, ConsoleColor.HIBLUE + message + ConsoleColor.RESET, params);
    }

    public void info(String message, Object... params) {
        log(LoggingLevel.INFO, message, params);
    }

    public void state(String message, Object... params) {
        log(LoggingLevel.STATE, ConsoleColor.GREEN + message + ConsoleColor.RESET, params);
    }

    public String input(String message, Object... params) {
        log(LoggingLevel.INPUT, ConsoleColor.HICYAN + message + ConsoleColor.RESET, params);
        return scanner.nextLine();
    }

    public void warn(String message, Object... params) {
        log(LoggingLevel.WARN, ConsoleColor.HIYELLOW + message + ConsoleColor.RESET, params);
    }

    public void error(String message, Object... params) {
        log(LoggingLevel.ERROR, ConsoleColor.HIRED + message + ConsoleColor.RESET, params);
    }

    private String formatMessage(String message, Object... params) {
        String formatted = message;
        for (Object param : params) {
            formatted = formatted.replaceFirst("\\{}", param == null ? "null" : param.toString());
        }
        return formatted;
    }
}