/**
 * Enum representing the fixed time slots available in the school day.
 * Each period is associated with a start and end time.
 * 
 * @author H.M.Ishara Lakshitha Bandara
 */
public enum Period {
    ONE("08:00", "09:00"),
    TWO("09:00", "10:00"),
    THREE("10:00", "11:00"),
    FOUR("11:00", "12:00"),
    LUNCH("12:00", "13:00"),  // The gap in the schedule
    FIVE("13:00", "14:00"),
    SIX("14:00", "15:00"),
    SEVEN("15:00", "16:00");

    private final String startTime;
    private final String endTime;

    /**
     * Constructor for Period enum.
     * @param startTime Start time of the period
     * @param endTime End time of the period
     */
    Period(String startTime, String endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    /**
     * Returns the time range as a formatted string.
     * @return Time range in format "HH:MM - HH:MM"
     */
    public String getTimeRange() {
        return String.format("%s - %s", startTime, endTime);
    }

    /**
     * Utility method to get the total number of slots.
     * Useful for array sizing.
     * @return Number of periods in the day
     */
    public static int getSlotCount() {
        return values().length;
    }
}
