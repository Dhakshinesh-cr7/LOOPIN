import java.util.Scanner;

public class SocialController {
    private final MemberService members;
    private final EventMatchingService matching;
    private final InputValidator input;

    public SocialController(MemberService members, EventMatchingService matching, Scanner scanner) {
        this.members = members; this.matching = matching; this.input = new InputValidator(scanner);
    }

    public void start() {
        int choice;
        do {
            System.out.println("\n========== LOOPIN ==========");
            System.out.println("1. Add Members\n2. View All Members\n3. Check Interest Tag as Subsequence");
            System.out.println("4. Merge Two Event Attendee Lists\n5. Find Common Members Across Events");
            System.out.println("6. Compare Two Event Attendee Lists\n7. Find Three Members Matching Group Activity Criteria");
            System.out.println("8. Find Member Pairs With Given Combined Activity Score");
            System.out.println("9. Find Members With a Given Activity Score Difference\n10. Exit");
            choice = input.readInt("Enter your choice: ");
            switch (choice) {
                case 1: addMember(); break;
                case 2: viewMembers(); break;
                case 3: checkSubsequence(); break;
                case 4: mergeLists(); break;
                case 5: commonMembers(); break;
                case 6: compareLists(); break;
                case 7: threeSum(); break;
                case 8: pairSum(); break;
                case 9: pairDifference(); break;
                case 10: System.out.println("Thank you for using LoopIn!"); break;
                default: System.out.println("Invalid choice. Select 1 to 10.");
            }
        } while (choice != 10);
    }

    private void addMember() {
        int id = input.readInt("Member ID: ");
        String name = input.readText("Username: ");
        String interest = input.readText("Interest Tagline: ");
        int score = input.readInt("Activity Score (0-100): ");
        if (members.registerMember(new Member(id, name, interest, score))) System.out.println("Member registered successfully!");
        else System.out.println("Registration failed. Check ID, fields, score range or duplicate ID.");
    }

    private void viewMembers() {
        Member[] all = members.getAllMembers();
        if (all.length == 0) { System.out.println("No members registered yet."); return; }
        System.out.printf("%-8s %-18s %-24s %-5s%n", "ID", "Username", "Interest Tagline", "Score");
        for (Member m : all) System.out.println(m);
    }

    private void checkSubsequence() {
        String key = input.readText("Interest Keyword: ");
        String tagline = input.readText("Profile Tagline: ");
        System.out.println(matching.checkInterestSubsequence(key, tagline) ? key + " is present as a subsequence." : key + " is not present as a subsequence.");
    }
    private void mergeLists() {
        int[] a = input.readSortedIds("Event A"), b = input.readSortedIds("Event B");
        System.out.println("Merged Attendee List: " + java.util.Arrays.toString(matching.mergeAttendeeLists(a, b)));
    }
    private void commonMembers() {
        int[] a = input.readSortedIds("Event A"), b = input.readSortedIds("Event B");
        int[] result = matching.findCommonMembers(a, b);
        System.out.println("Common Members: " + java.util.Arrays.toString(result));
        System.out.println("Total Common Members: " + result.length);
    }
    private void compareLists() {
        int[] a = input.readSortedIds("Event A"), b = input.readSortedIds("Event B");
        int[][] r = matching.compareEventAttendees(a, b);
        System.out.println("Members in Both Events: " + java.util.Arrays.toString(r[0]));
        System.out.println("Only in Event A: " + java.util.Arrays.toString(r[1]));
        System.out.println("Only in Event B: " + java.util.Arrays.toString(r[2]));
    }
    private void threeSum() {
        int target = input.readInt("Target Activity Score: ");
        Member[][] result = matching.findThreeMembersByActivityScore(target);
        for (Member[] group : result) System.out.println(group[0].getUsername() + " (" + group[0].getActivityScore() + ") + " + group[1].getUsername() + " (" + group[1].getActivityScore() + ") + " + group[2].getUsername() + " (" + group[2].getActivityScore() + ") = " + target);
        System.out.println("Total Matching Combinations: " + result.length);
    }
    private void pairSum() {
        int target = input.readInt("Target Combined Activity Score: ");
        Member[][] result = matching.findMemberPairsByActivityScore(target);
        for (Member[] pair : result) System.out.println(pair[0].getUsername() + " (" + pair[0].getActivityScore() + ") + " + pair[1].getUsername() + " (" + pair[1].getActivityScore() + ") = " + target);
        System.out.println("Total Matching Pairs: " + result.length);
    }
    private void pairDifference() {
        int target = input.readInt("Target Activity Score Difference: ");
        Member[][] result = matching.findMembersByActivityDifference(target);
        for (Member[] pair : result) System.out.println(pair[0].getUsername() + " (" + pair[0].getActivityScore() + ") and " + pair[1].getUsername() + " (" + pair[1].getActivityScore() + ") -> Difference: " + target);
        System.out.println("Total Matching Pairs: " + result.length);
    }
}
