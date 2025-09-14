import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a university society with a name, description, and list of members.
 * Demonstrates composition through its list of members.
 */
public class Society implements Serializable {
    private String name; // The name of the society
    private String description; // A description of the society's purpose
    private List<Member> members; // A list to store all members of this society. Composition is used here, as the Society "has" members.

    //Constructs a Society with a specified name, description, and an initial member
    public Society(String name, String description, Member initialMember) {
        this.name = name;
        this.description = description;
        this.members = new ArrayList<>();
        members.add(initialMember);  // Adds an initial member as required
    }

    // Methods for managing members in this society
    public void addMember(Member member) {
        members.add(member);
    }


    //Removes a member from the society by their student ID.
    //Uses a lambda expression to find and remove members matching the specified ID.
    public void removeMemberById(String studentId) {
        members.removeIf(m -> m.getStudentId().equals(studentId));
    }


    //Searches for members in this society by a keyword, case-insensitively.
    public List<Member> searchMembers(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return members.stream()
                .filter(m -> m.getName().toLowerCase().contains(lowerKeyword) ||
                        m.getStudentId().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }

    // Getters for encapsulation
    public String getName() {
        return name;
    }

    public String getDescription() {

        return description;
    }

    public List<Member> getMembers() {

        return members;
    }


    // Provides a string representation of the society, including its name, description, and members.
    @Override
    public String toString() {

        return "Society: " + name + "\nDescription: " + description + "\nMembers: " + members;
    }
}

