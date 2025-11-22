/**
 * Represents the academic content/subject.
 * Immutable design with final fields to prevent side effects.
 * 
 * @author H.M.Ishara Lakshitha Bandara
 */
public class Subject {
    private final String code;
    private final String name;

    /**
     * Constructor for Subject.
     * @param code Subject code (e.g., "MATH101")
     * @param name Full name of the subject
     */
    public Subject(String code, String name) {
        this.code = code;
        this.name = name;
    }

    /**
     * Gets the subject code.
     * @return Subject code
     */
    public String getCode() {
        return code;
    }

    /**
     * Gets the subject name.
     * @return Subject name
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + code + ")";
    }
}
