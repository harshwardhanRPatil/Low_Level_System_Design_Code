package Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Good_Code;



// very IMP topic
// now we are not Tight Coupling as in future we can change the as per the use in per ordera and make it easy for the testing
// it is very populer in the payment as user can select any payment they want
// it also solve the

// IT cover the SOLD from the SOLID I not need as we have over own for the resposiblity


import Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Good_Code.Concrete_Loggers.DatabaseLogger;
import Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Good_Code.Concrete_Notifiers.EmailNotifier;
import Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Interface.LoggingService;
import Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Interface.NotificationService;

public class Main {
    public static void main(String[] args) {
        // Usage with dependency injection
        NotificationService emailNotifier = new EmailNotifier();
        LoggingService logger = new DatabaseLogger();
        OrderService orderService = new OrderService(emailNotifier, logger);
    }
}
