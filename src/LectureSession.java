/**
 * The atomic unit of the schedule.
 * Links a Subject, ClassRoom, and Student Group together.
 * Immutable design prevents accidental modifications.
 * 
 * @author H.M.Ishara Lakshitha Bandara
 */
public class LectureSession {
    private final Subject subject;
    private final ClassRoom room;
    private final String studentGroup;  // e.g., "Year 12-A"

    /**
     * Constructor for LectureSession.
     * @param subject The subject being taught
     * @param room The classroom location
     * @param studentGroup The group of students
     */
    public LectureSession(Subject subject, ClassRoom room, String studentGroup) {
        this.subject = subject;
        this.room = room;
        this.studentGroup = studentGroup;
    }

    /**
     * Gets the subject.
     * @return Subject object
     */
    public Subject getSubject() {
        return subject;
    }

    /**
     * Gets the classroom.
     * @return ClassRoom object
     */
    public ClassRoom getRoom() {
        return room;
    }

    /**
     * Gets the student group.
     * @return Student group identifier
     */
    public String getStudentGroup() {
        return studentGroup;
    }

    @Override
    public String toString() {
        // Format strictly for console display
        return subject.getCode();
    }
}
