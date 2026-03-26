package Design_Principles.Solid_Principle.Dependency_Inversion_Principle.Interface;

public interface LoggingService {
    void logMessage(String message);
    void logError(String error);
}
