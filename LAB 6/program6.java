import java.util.Scanner;

public class EmailOperations {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        // 1. Length
        System.out.println("Length: " + email.length());

        // 2. Extract username
        int pos = email.indexOf('@');
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        // 3. Extract domain and compare
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Belongs to BMSCE");
        else
            System.out.println("Does not belong to BMSCE");

        // 4. Convert to lowercase
        String lower = email.toLowerCase();
        System.out.println("Lowercase: " + lower);

        // 5. Check prefix
        System.out.print("Enter registration number prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Email starts with the prefix");
        else
            System.out.println("Email does not start with the prefix");

        // 6. Check ending
        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Valid domain ending");
        else
            System.out.println("Invalid domain ending");

        // 7. Replace domain
        String updated = email.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated email: " + updated);

        // 8. Check character or sequence
        System.out.print("Enter sequence to search: ");
        String seq = sc.nextLine();

        if (email.contains(seq))
            System.out.println("Sequence found");
        else
            System.out.println("Sequence not found");

        // 9. Remove leading and trailing spaces
        String trimmed = email.trim();
        System.out.println("Trimmed email: " + trimmed);

        // 10. Compare two email addresses
        System.out.print("Enter another email address: ");
        String email2 = sc.nextLine();

        if (email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("Both emails are identical");
        else
            System.out.println("Emails are different");

        sc.close();
        System.out.println("Chinmaye R 1WN25CS055");
    }
}
