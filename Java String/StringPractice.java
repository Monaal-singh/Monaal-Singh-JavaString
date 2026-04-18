
public class StringPractice {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "World";

        // length()
        System.out.println("Length of first string: " + str1.length());

        // concat()
        System.out.println("Concatenated string: " + str1.concat(" " + str2));

        // toUpperCase() and toLowerCase()
        System.out.println("First string in uppercase: " + str1.toUpperCase());
        System.out.println("Second string in lowercase: " + str2.toLowerCase());

        // substring()
        System.out.println("Substring of first string (0 to 3): " + str1.substring(0, 3));

        // equals()
        System.out.println("Are the two strings equal? " + str1.equals(str2));

        // replace()
        System.out.println("First string after replace: " + str1.replace('l', 'p'));

        // charAt()
        System.out.println("Character at index 1 of second string: " + str2.charAt(1));
    }
}
