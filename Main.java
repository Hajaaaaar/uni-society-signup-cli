import java.io.IOException;
import java.util.Scanner;
import java.util.List;


/**
 * Main class to interact with users via command-line.
 * Handles displaying options, taking input, and calling the appropriate SocietyManager methods.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner for reading user input
        SocietyManager manager = new SocietyManager(); // Manages society data

        //Loop to display menu and process user choices
        while (true) {
            System.out.println("\nUniversity Society Signup System");
            System.out.println("1. List all societies");
            System.out.println("2. View society details");
            System.out.println("3. Add a new society");
            System.out.println("4. Add member to a society");
            System.out.println("5. Remove a society");
            System.out.println("6. Search members by name");
            System.out.println("7. Remove members by ID");
            System.out.println("8. Save data");
            System.out.println("9. Load data");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt(); // Get user's menu choice
            scanner.nextLine();  // Newline to avoid input issues

            try {
                switch (choice) {
                    case 1:
                        // List the names of all societies
                        manager.listSocieties().forEach(s -> System.out.println(s.getName()));
                        break;
                    case 2:
                        // View details of a specific society
                        System.out.print("Enter society name: ");
                        String societyName = scanner.nextLine();
                        manager.findSocietyByName(societyName).ifPresentOrElse(
                                System.out::println,
                                () -> System.out.println("Society not found.")
                        );
                        break;
                    case 3:
                        // Add a new society with an initial member
                        System.out.print("Enter new society name: ");
                        String newSocietyName = scanner.nextLine();
                        System.out.print("Enter description: ");
                        String description = scanner.nextLine();
                        System.out.print("Enter initial member name: ");
                        String memberName = scanner.nextLine();
                        System.out.print("Enter initial member ID: ");
                        String memberId = scanner.nextLine();
                        System.out.print("Enter initial member email: ");
                        String email = scanner.nextLine();
                        manager.addSociety(new Society(newSocietyName, description, new Member(memberName, memberId, email)));
                        System.out.println("Society added successfully.");
                        break;
                    case 4:
                        // Add a new member to an existing society
                        System.out.print("Enter society name: ");
                        String societyForMember = scanner.nextLine();
                        manager.findSocietyByName(societyForMember).ifPresentOrElse(soc -> {
                            System.out.print("Enter member name: ");
                            String name = scanner.nextLine();
                            System.out.print("Enter member ID: ");
                            String id = scanner.nextLine();
                            System.out.print("Enter member email: ");
                            String memberEmail = scanner.nextLine();
                            soc.addMember(new Member(name, id, memberEmail));
                            System.out.println("Member added successfully.");
                        }, () -> System.out.println("Society not found."));
                        break;
                    case 5:
                        // Remove a society by its name
                        System.out.print("Enter society name to remove: ");
                        String nameToRemove = scanner.nextLine();
                        manager.removeSocietyByName(nameToRemove);
                        System.out.println("Society removed successfully.");
                        break;
                    case 6:
                        // Search for members across all societies by keyword
                        System.out.print("Enter name of member: ");
                        String keyword = scanner.nextLine();
                        List<Member> searchResults = manager.searchMembersAcrossSocieties(keyword);
                        if (searchResults.isEmpty()) {
                            System.out.println("No member found with this name.");
                        } else {
                            searchResults.forEach(System.out::println);
                        }
                        break;
                    case 7:
                        // Remove a member by student ID across all societies
                        System.out.print("Enter student ID of member to remove: ");
                        String studentIdToRemove = scanner.nextLine();
                        boolean removed = manager.removeMemberByIdAcrossSocieties(studentIdToRemove);
                        if (removed) {
                            System.out.println("Member removed successfully.");
                        } else {
                            System.out.println("No member found with this student ID.");
                        }
                        break;
                    case 8:
                        // Save society data to a specified file
                        System.out.print("Enter filename to save data: ");
                        String saveFilename = scanner.nextLine();
                        manager.saveToFile(saveFilename);
                        System.out.println("Data saved successfully.");
                        break;
                    case 9:
                        // Load society data from a specified file
                        System.out.print("Enter filename to load data: ");
                        String loadFilename = scanner.nextLine();
                        manager.loadFromFile(loadFilename);
                        System.out.println("Data loaded successfully.");
                        break;
                    case 10:
                        // Exit the program
                        System.out.println("Exiting program.");
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error: " + e.getMessage()); // Handle file I/O errors
            }
        }
    }
}
