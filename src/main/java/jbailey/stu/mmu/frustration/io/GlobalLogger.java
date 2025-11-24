package jbailey.stu.mmu.frustration.io;

public class GlobalLogger {
    private static final FrustrationLogger GLOBAL_LOGGER = new FrustrationLogger(GlobalLogger.class);

    private GlobalLogger() { } // prevent instantiation

    public static FrustrationLogger getLogger() {
        return GLOBAL_LOGGER;
    }

    public static void setLevel(LoggingLevel level) {
        GLOBAL_LOGGER.setLevel(level);
    }
}
