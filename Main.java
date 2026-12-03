import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Member> members = new ArrayList<>();

        int choice;
        do {
            System.out.println("\nSports facility system");
            System.out.println("1. View register");
            System.out.println("2. Enter member");
            System.out.println("3. Remove member");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println("\nSports facility members");
                System.out.println("=====================================================");
                if (members.isEmpty()) {
                    System.out.println("The register is empty.");
                } else {
                    for (Member member : members) {
                        member.DisplayMember();
                    }
                }
            } else if (choice == 2) {
                System.out.println("\nEnter member details");
                int memberID;
                boolean duplicateID;
                do {
                    System.out.print("Member ID: ");
                    memberID = scanner.nextInt();
                    scanner.nextLine();

                    duplicateID = false;
                    for (Member member : members) {
                        if (member.getMemberID() == memberID) {
                            duplicateID = true;
                            System.out.println("That member ID is already in use. Please enter a different ID.");
                            break;
                        }
                    }
                } while (duplicateID);

                System.out.print("Name: ");
                String name = scanner.nextLine();

                System.out.print("Contact details: ");
                String contactDetails = scanner.nextLine();

                System.out.print("Membership type: ");
                String membershipType = scanner.nextLine();

                members.add(new Member(memberID, name, contactDetails, membershipType));
                System.out.println("Member added to the register.");
            } else if (choice == 3) {
                if (members.isEmpty()) {
                    System.out.println("There are no members to remove.");
                } else {
                    System.out.print("Enter the ID of the member to remove: ");
                    int memberID = scanner.nextInt();
                    scanner.nextLine();

                    boolean removed = members.removeIf(member -> member.getMemberID() == memberID);
                    if (removed) {
                        System.out.println("Member removed from the register.");
                    } else {
                        System.out.println("No member found with that ID.");
                    }
                }
            } else if (choice != 4) {
                System.out.println("Invalid option. Please choose 1, 2, 3, or 4.");
            }
        } while (choice != 4);

        System.out.println("Exiting the system.");
        scanner.close();
    }
}