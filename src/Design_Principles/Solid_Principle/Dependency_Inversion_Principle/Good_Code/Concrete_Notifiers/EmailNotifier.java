package Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Good_Code.Concrete_Notifiers;

import Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Interface.NotificationService;

public class EmailNotifier implements NotificationService {
    @Override
    public void sendNotification(String message) {
        // Email specific implementation
    }
}
