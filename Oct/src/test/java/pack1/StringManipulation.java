package pack1;

public class StringManipulation {
    public static void main(String[] args) {
        String fullName = "   John Doe   ";

        // Remove leading and trailing spaces
        String trimmedName = fullName.trim();

        // Convert to uppercase
        String upperCaseName = trimmedName.toUpperCase();

        // Extract first and last name
        String firstName = trimmedName.substring(0, trimmedName.indexOf(" "));
        String lastName = trimmedName.substring(trimmedName.indexOf(" ") + 1);

        // Display
        System.out.println("Original Name: '" + fullName + "'");
        System.out.println("Trimmed Name: " + trimmedName);
        System.out.println("Uppercase Name: " + upperCaseName);
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
    }
}
