package jbailey.stu.mmu.frustration.infrastructure.console;

// External Imports
import lombok.Getter;

@Getter
public final class ConsoleColor {
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    //Regular background
    public static final String BLACKBG = "\u001B[40m";
    public static final String REDBG = "\u001B[41m";
    public static final String GREENBG = "\u001B[42m";
    public static final String YELLOWBG = "\u001B[43m";
    public static final String BLUEBG = "\u001B[44m";
    public static final String MAGENTABG = "\u001B[45m";
    public static final String CYANBG = "\u001B[46m";
    public static final String WHITEBG = "\u001B[47m";

    //High intensty background
    public static final String BLACKHIBG = "\u001B[100m";
    public static final String REDHIBG = "\u001B[101m";
    public static final String GREENHIBG = "\u001B[102m";
    public static final String YELLOWHIBG = "\u001B[103m";
    public static final String BLUEHIBG = "\u001B[104m";
    public static final String MAGENTAHIBG = "\u001B[105m";
    public static final String CYANHIBG = "\u001B[106m";
    public static final String WHITEHIBG = "\u001B[107m";

    //High intensty text
    public static final String HIBLACK = "\u001B[90m";
    public static final String HIRED = "\u001B[91m";
    public static final String HIGREEN = "\u001B[92m";
    public static final String HIYELLOW = "\u001B[93m";
    public static final String HIBLUE = "\u001B[94m";
    public static final String HIMAGENTA = "\u001B[95m";
    public static final String HICYAN = "\u001B[96m";
    public static final String HIWHITE = "\u001B[97m";

    public static final String RESET = "\u001B[0m";
}
