package Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Ugly_Code;

public class OrderService {
    private EmailNotifier emailNotifier;
    private DatabaseLogger logger;


    // as you can see we have the tight couple
    // if we want t0 change in future we need to change the code
    // it is hard to test as code is TC
    public OrderService() {
        // Direct dependencies on concrete implementations
        this.emailNotifier = new EmailNotifier();
        this.logger = new DatabaseLogger();
    }

    public void placeOrder(Order order) {
        // Process order
        emailNotifier.sendEmail("Order #" + order.getId() + " placed successfully");
        logger.logTransaction("Order placed: " + order.getId());
    }
}
