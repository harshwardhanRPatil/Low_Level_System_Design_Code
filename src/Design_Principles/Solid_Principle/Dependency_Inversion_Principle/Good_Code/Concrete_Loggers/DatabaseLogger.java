package Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Good_Code.Concrete_Loggers;

import Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Interface.LoggingService;

public class DatabaseLogger implements LoggingService {
    @Override
    public void logMessage(String message) {
        // Database logging implementation
    }

    @Override
    public void logError(String error) {
        // Error logging implementation
    }
}
