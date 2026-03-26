package Creational_Design_Patterns.Singleton_Design_Pattern.Good_Code;


// there stilla  isue as we aca have A and B try to access it at same time adn both cansee that is not assing and will assing 2 time
// that will cause the sync issue i think it case a raise contion
public class Logger {
    private static Logger logger = null;
    private Logger() {} // Private constructor to prevent external instantiation

    public static Logger getLogger() {
        if (logger == null) {
            logger = new Logger(); // New instance only if one doesn't exist
        }
        return logger;
    }
    public void log(String message) {
        System.out.println("Log: " + message);
    }
}
