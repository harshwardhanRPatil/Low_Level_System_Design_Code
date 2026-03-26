package Creational_Design_Patterns.Singleton_Design_Pattern.Ugly_Code;

public class UserService {
    public void login(String username) {
        Logger logger = new Logger();  // Another new instance created
        logger.log("User " + username + " logged in.");
    }
}
