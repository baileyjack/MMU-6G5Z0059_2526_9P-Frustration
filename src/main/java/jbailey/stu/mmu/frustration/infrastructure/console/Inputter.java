package jbailey.stu.mmu.frustration.infrastructure.console;

public class Inputter {
    private static final FrustrationLogger GLOBAL_INPUT_LOGGER = new FrustrationLogger(Inputter.class);

    private Inputter() { }

    public static FrustrationLogger getLogger() {
        return GLOBAL_INPUT_LOGGER;
    }
}
