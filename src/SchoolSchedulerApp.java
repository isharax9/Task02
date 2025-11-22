/**
 * Main application driver for the School Timetable Scheduler.
 * Demonstrates the complete functionality of the system including:
 * - Schedule creation and initialization
 * - Class assignment with conflict detection
 * - Class removal
 * - Exception handling for conflicts
 * - Console visualization
 * 
 * @author H.M.Ishara Lakshitha Bandara
 */
public class SchoolSchedulerApp {
    
    public static void main(String[] args) {
        
        // 1. Setup Phase: Create Metadata
        System.out.println("=== School Timetable Scheduler System ===");
        System.out.println("Initializing system components...\n");
        
        Subject math = new Subject("MATH101", "Calculus");
        Subject phys = new Subject("PHYS201", "Physics");
        Subject cs = new Subject("CS303", "Data Structures");
        Subject chem = new Subject("CHEM202", "Organic Chemistry");
        Subject eng = new Subject("ENG101", "English Literature");
        
        ClassRoom r101 = new ClassRoom("101", 30);
        ClassRoom r202 = new ClassRoom("202", 25);
        ClassRoom lab = new ClassRoom("LAB-A", 20);
        ClassRoom auditorium = new ClassRoom("AUD-1", 100);
        
        // 2. Create Teacher Schedule
        TeacherSchedule mySchedule = new TeacherSchedule("Mr. John Doe");
        
        try {
            // 3. Perform Scheduling: Input Simulation
            System.out.println("--- Initiating Schedule Operations ---\n");
            
            // Successful assignments
            mySchedule.assignClass(Day.MONDAY, Period.ONE, 
                new LectureSession(math, r101, "Gr-10A"));
            
            mySchedule.assignClass(Day.MONDAY, Period.TWO, 
                new LectureSession(math, r101, "Gr-10B"));
            
            mySchedule.assignClass(Day.MONDAY, Period.THREE, 
                new LectureSession(cs, lab, "SE-Year3"));
            
            mySchedule.assignClass(Day.TUESDAY, Period.ONE, 
                new LectureSession(phys, r202, "Gr-11A"));
            
            mySchedule.assignClass(Day.TUESDAY, Period.FIVE, 
                new LectureSession(chem, lab, "Gr-12B"));
            
            mySchedule.assignClass(Day.WEDNESDAY, Period.TWO, 
                new LectureSession(eng, auditorium, "Gr-10C"));
            
            mySchedule.assignClass(Day.WEDNESDAY, Period.THREE, 
                new LectureSession(cs, lab, "SE-Finals"));
            
            mySchedule.assignClass(Day.THURSDAY, Period.ONE, 
                new LectureSession(math, r101, "Gr-11B"));
            
            mySchedule.assignClass(Day.FRIDAY, Period.TWO, 
                new LectureSession(phys, r202, "Gr-12A"));
            
            System.out.println();
            
            // Test Removing a class
            System.out.println("--- Testing Class Removal ---\n");
            mySchedule.removeClass(Day.FRIDAY, Period.SIX);  // Should warn: empty
            mySchedule.removeClass(Day.FRIDAY, Period.TWO);  // Should clear successfully
            
            System.out.println();
            
            // Re-add a class to Friday
            mySchedule.assignClass(Day.FRIDAY, Period.TWO, 
                new LectureSession(cs, lab, "Gr-10A"));
            
            System.out.println();
            
            // 4. Conflict Simulation: The Clever Test
            System.out.println("--- Attempting Conflict Injection ---\n");
            System.out.println("Trying to book Monday Period ONE again (should fail)...");
            
            // Try to book Monday Period ONE again - this should throw exception
            mySchedule.assignClass(Day.MONDAY, Period.ONE, 
                new LectureSession(phys, lab, "Gr-11"));
            
        } catch (ScheduleConflictException e) {
            // 5. Error Handling
            System.err.println("\n⛔ OPERATION BLOCKED: " + e.getMessage());
        }
        
        // 6. Visualization
        System.out.println("\n--- Final Schedule Display ---");
        ScheduleVisualizer.printSchedule(mySchedule);
        
        // 7. Performance Summary
        System.out.println("\n=== System Performance Analysis ===");
        System.out.println("Time Complexity:");
        System.out.println("  - Assignment: O(1)");
        System.out.println("  - Conflict Check: O(1)");
        System.out.println("  - Removal: O(1)");
        System.out.println("\nData Structure: Hybrid EnumMap<Day, LectureSession[]>");
        System.out.println("Memory Footprint: ~160 bytes for structure (5 days × 8 periods)");
        System.out.println("\nAll operations completed successfully!");
    }
}
