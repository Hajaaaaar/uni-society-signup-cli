import java.io.Serializable;

/**
 * Represents a member of a society with a name and student ID.
 * This class is serializable for easy file saving and loading.
 */
public class Member implements Serializable {
    private String name;     // The member's name
    private String studentId; // The member's unique ID
    private String email; // The member's email address

    //Constructs a new Member with the specified name, student ID, and email
    public Member(String name, String studentId, String email) {
        this.name = name;
        this.studentId = studentId;
        this.email = email;
    }

    // Getters for encapsulation
    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getEmail() {
        return email;
    }

    //Provides a string representation of the member, including their name, student ID, and email.
    @Override
    public String toString() {
        return "Name: " + name + ", Student ID: " + studentId + ", Email: " + email ;
    }
}
