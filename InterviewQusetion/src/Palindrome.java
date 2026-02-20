public class Palindrome {

    public static void main(String[] args) {

        String str = "Madam";     // Original string
        String reverse = "";      // Empty string to store reversed value

        // Loop starts from last index and moves to first index
        for (int i = str.length() - 1; i >= 0; i--) {
            
            // Add each character to reverse string
            reverse = reverse + str.charAt(i);
        }

        // Compare original string and reversed string (ignore case difference)
        if (str.equalsIgnoreCase(reverse)) {
            
            System.out.println(str + " is a Palindrome");  // If same, it is palindrome
        
        } else {
            
            System.out.println(str + " is Not a Palindrome");  // If not same, not palindrome
        }
    }
}
