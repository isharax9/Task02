/**
 * Renders the internal data structure into a human-readable ASCII table.
 * Mimics the visual structure of a spreadsheet without GUI libraries.
 * 
 * @author H.M.Ishara Lakshitha Bandara
 */
public class ScheduleVisualizer {
    private static final int COL_WIDTH = 18;

    /**
     * Prints the complete weekly schedule in table format.
     * @param schedule The teacher's schedule to display
     */
    public static void printSchedule(TeacherSchedule schedule) {
        System.out.println();
        printLine();
        System.out.printf("| %-60s |\n", "TIMETABLE FOR " + schedule.getTeacherName().toUpperCase());
        printLine();
        
        // Print Header (Days)
        System.out.printf("| %-" + COL_WIDTH + "s", "TIME / DAY");
        for (Day day : Day.values()) {
            System.out.printf("| %-" + COL_WIDTH + "s", day);
        }
        System.out.println("|");
        printLine();
        
        // Print Rows (Periods)
        for (Period period : Period.values()) {
            // Print Time Column
            System.out.printf("| %-" + COL_WIDTH + "s", period.getTimeRange());
            
            // Loop through each day for this specific time slot (Grid traversal)
            for (Day day : Day.values()) {
                LectureSession session = schedule.getSession(day, period);
                String content;
                
                if (period == Period.LUNCH) {
                    content = "--- LUNCH ---";
                } else if (session != null) {
                    content = session.toString();
                } else {
                    content = "---";
                }
                
                // Truncate if too long to prevent table breaking
                if (content.length() > COL_WIDTH) {
                    content = content.substring(0, COL_WIDTH - 3) + "...";
                }
                
                System.out.printf("| %-" + COL_WIDTH + "s", content);
            }
            System.out.println("|");
        }
        printLine();
    }

    /**
     * Prints a horizontal divider line for the table.
     */
    private static void printLine() {
        System.out.print("+");
        // Time column
        for (int i = 0; i < COL_WIDTH + 1; i++) System.out.print("-");
        // Day columns
        for (Day d : Day.values()) {
            System.out.print("+");
            for (int i = 0; i < COL_WIDTH + 1; i++) System.out.print("-");
        }
        System.out.println("+");
    }
}
