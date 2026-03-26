package Creational_Design_Patterns.Singleton_Design_Pattern.Good_Code.Thread_Safe_Logger;


// this will make sure we acre not creatingthe instace 2 time and make it sure we have 1 instance accori the object
public class Logger {

    private static volatile Logger instance; // volatile keyword ensures visibility across threads
    private Logger() {} // Private constructor to prevent instantiation

    public static Logger getInstance() {
        if (instance == null) { // First check (no synchronization needed here)
            synchronized (Logger.class) { // Synchronize only when creating the instance
                if (instance == null) { // Second check (inside synchronized block)
                    instance = new Logger(); // Create the instance if it's still null
                }
            }
        }
        return instance; // Return the single instance
    }

    public void log(String message) {
        System.out.println("Log: " + message);
    }
}
