/**
 * Custom exception to signal scheduling conflicts.
 * Thrown when attempting to assign a teacher to two classes at the same time.
 * 
 * @author H.M.Ishara Lakshitha Bandara
 */
public class ScheduleConflictException extends Exception {
    
    /**
     * Constructor with detailed error message.
     * @param message Description of the conflict
     */
    public ScheduleConflictException(String message) {
        super(message);
    }
}
