package ashwin.lld.design_patterns.creational.singleton;

public class Logger {

    private static Logger instance;
    private Logger() {
        // Private constructor to prevent instantiation outside this class
    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
}
