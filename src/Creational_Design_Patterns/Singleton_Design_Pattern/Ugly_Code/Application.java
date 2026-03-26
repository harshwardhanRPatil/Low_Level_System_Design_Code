package Creational_Design_Patterns.Singleton_Design_Pattern.Ugly_Code;


// as we can see every time we are creating a  new logger object even we need one that work all the application
// consider we have the DBconnection and say use new connection every time it will decres the perfomace and every call have it own connection
// time and response will be deplay
public class Application {
    public void run() {
        Logger logger = new Logger();  // New instance created every time
        logger.log("Application started.");
    }
}
