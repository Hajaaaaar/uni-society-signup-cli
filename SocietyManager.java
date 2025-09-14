import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Manages all societies, allowing users to add, remove, search, save, and load societies.
 * This class demonstrates encapsulation by exposing only necessary methods and data to other classes.

 *  Purpose: SocietyManager serves as the main access point for operations on societies,
 *  isolating society management details from other parts of the application.
 */
public class SocietyManager {
    private List<Society> societies; // List to store all societies. Composition is used as this manager "has" societies

    //Constructs a new SocietyManager with an empty list of societies
    public SocietyManager() {
        this.societies = new ArrayList<>();
        initializeSampleSocieties();  // Initializes with sample societies for the user
    }


    //Adds sample societies. This method is private as it’s only intended to be used during initialization
    private void initializeSampleSocieties() {
        societies.add(new Society("History Society", "A society to take you back into the past.",
                new Member("Hajar", "S1234", "hajar@cardiff.ac.uk")));
        societies.add(new Society("Art Society", "A society for picasso lovers.",
                new Member("Sara", "S5678", "sara@cardiff.ac.uk")));
    }

    //Adds a new society to the list of societies
    public void addSociety(Society society) {
        societies.add(society);
    }

    //Removes a society from the list by its name, using case-insensitive comparison
    public void removeSocietyByName(String name) {
        societies.removeIf(s -> s.getName().equalsIgnoreCase(name));
    }

    //Finds a society by its name, using case-insensitive comparison
    public Optional<Society> findSocietyByName(String name) {
        return societies.stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    //Returns the list of all societies managed by this manager
    public List<Society> listSocieties() {
        return societies;
    }

    //Searches for members across all societies by a keyword
    public List<Member> searchMembersAcrossSocieties(String keyword) {
        List<Member> results = new ArrayList<>();
        for (Society society : societies) {
            results.addAll(society.searchMembers(keyword));
        }
        return results;
    }

    //Searches all societies for a member with the specified student ID and removes them if found.
    public boolean removeMemberByIdAcrossSocieties(String studentId) {
        for (Society society : societies) {
            if (society.getMembers().stream().anyMatch(m -> m.getStudentId().equals(studentId))) {
                society.removeMemberById(studentId);  // Remove member from the society
                return true;  // Return true if member was found and removed
            }
        }
        return false;  // Return false if no member with the specified ID was found
    }

    // Serialization: Saving societies to a file
    // Allow saving data between sessions
    public void saveToFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(societies);
        }
    }

    // Deserialization: Loading societies from a file
    // Restoring data from previous sessions
    public void loadFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            societies = (List<Society>) ois.readObject();
        }
    }
}
