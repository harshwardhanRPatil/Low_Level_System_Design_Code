package Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Good_Code;

import Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Interface.LoggingService;
import Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Interface.NotificationService;

public class OrderService {
    private final NotificationService notificationService;
    private final LoggingService loggingService;

    // Constructor injection of dependencies
    public OrderService(NotificationService notificationService,
                        LoggingService loggingService) {
        this.notificationService = notificationService;
        this.loggingService = loggingService;
    }
}
