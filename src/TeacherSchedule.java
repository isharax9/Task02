import java.util.EnumMap;
import java.util.Map;

/**
 * Manages the weekly schedule for a single teacher.
 * 
 * Data Structure: Map<Day, LectureSession[]>
 * 
 * Justification:
 * 1. EnumMap for Days: Fast, memory efficient, ordered by day naturally.
 * 2. Array for Periods: Fixed size Period.values().length, O(1) access.
 * 
 * This hybrid approach combines the type safety of EnumMap with the speed
 * of array indexing, achieving O(1) time complexity for all operations.
 * 
 * @author H.M.Ishara Lakshitha Bandara
 */
public class TeacherSchedule {
    private final String teacherName;
    private final Map<Day, LectureSession[]> weeklyGrid;

    /**
     * Constructor for TeacherSchedule.
     * Initializes the EnumMap and pre-populates with empty arrays.
     * @param teacherName Name of the teacher
     */
    public TeacherSchedule(String teacherName) {
        this.teacherName = teacherName;
        
        // Initialize the EnumMap. Pass the class token for type safety.
        this.weeklyGrid = new EnumMap<>(Day.class);
        
        // Pre-populate the grid with empty arrays.
        // This avoids NullPointerExceptions later when accessing a day.
        for (Day day : Day.values()) {
            weeklyGrid.put(day, new LectureSession[Period.getSlotCount()]);
        }
    }

    /**
     * Assigns a class to a specific slot.
     * 
     * Algorithm:
     * 1. Retrieve the day's array.
     * 2. Check the specific period index for existing data (Conflict Detection).
     * 3. If null, assign. If not null, throw exception.
     * 
     * Complexity: O(1) - constant time.
     * 
     * @param day Day of the week
     * @param period Time period
     * @param session Lecture session to assign
     * @throws ScheduleConflictException if slot is already occupied
     */
    public void assignClass(Day day, Period period, LectureSession session) 
            throws ScheduleConflictException {
        
        LectureSession[] dailySessions = weeklyGrid.get(day);
        int slotIndex = period.ordinal();  // Get integer index (0, 1, 2...)
        
        // HARD CONSTRAINT CHECK: Teacher Singularity
        if (dailySessions[slotIndex] != null) {
            LectureSession existing = dailySessions[slotIndex];
            throw new ScheduleConflictException(
                String.format("CONFLICT: %s is already teaching %s in %s at %s on %s.",
                    teacherName,
                    existing.getSubject().getName(),
                    existing.getRoom(),
                    period.getTimeRange(),
                    day)
            );
        }
        
        dailySessions[slotIndex] = session;
        System.out.printf("✓ Scheduled %s for %s on %s at %s.\n",
            session.getSubject().getCode(),
            teacherName,
            day,
            period);
    }

    /**
     * Removes a class from a specific slot.
     * Useful for modifying schedules (delete then add).
     * 
     * @param day Day of the week
     * @param period Time period
     */
    public void removeClass(Day day, Period period) {
        LectureSession[] dailySessions = weeklyGrid.get(day);
        
        if (dailySessions[period.ordinal()] != null) {
            dailySessions[period.ordinal()] = null;  // Remove reference
            System.out.printf("INFO: Cleared slot %s on %s.\n", period, day);
        } else {
            System.out.println("⚠ Slot was already empty.");
        }
    }

    /**
     * Retrieves a session at a specific time slot.
     * @param day Day of the week
     * @param period Time period
     * @return LectureSession or null if slot is empty
     */
    public LectureSession getSession(Day day, Period period) {
        return weeklyGrid.get(day)[period.ordinal()];
    }

    /**
     * Gets the teacher's name.
     * @return Teacher name
     */
    public String getTeacherName() {
        return teacherName;
    }
}
