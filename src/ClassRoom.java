/**
 * Represents a physical classroom resource.
 * Immutable design for thread safety.
 * 
 * @author H.M.Ishara Lakshitha Bandara
 */
public class ClassRoom {
    private final String roomId;
    private final int capacity;

    /**
     * Constructor for ClassRoom.
     * @param roomId Unique identifier for the room
     * @param capacity Maximum number of students
     */
    public ClassRoom(String roomId, int capacity) {
        this.roomId = roomId;
        this.capacity = capacity;
    }

    /**
     * Gets the room ID.
     * @return Room identifier
     */
    public String getRoomId() {
        return roomId;
    }

    /**
     * Gets the room capacity.
     * @return Maximum capacity
     */
    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "Room " + roomId;
    }
}
