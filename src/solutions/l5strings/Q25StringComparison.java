package solutions.l5strings;

public class Q25StringComparison {
    public static void main(String[] args) {
        String string1 = "Hello";
        String string2 = "Hello";
        String string3 = new String("Hello");

        // == checks if two variables point to the SAME object in memory.
        // .equals() checks if two strings have the same CHARACTERS.
        //
        // Java reuses identical string literals, so string1 and string2 are
        // the same object and == happens to be true. string3 is a new object
        // with the same text, so == is false even though the text matches.
        //
        // Why it matters: strings from user input, StringBuilder, or new String()
        // are always new objects, so == gives the wrong answer. Always use .equals().

        System.out.println("string1 == string2: " + (string1 == string2));      // true
        System.out.println("string1.equals(string2): " + string1.equals(string2)); // true
        System.out.println("string1 == string3: " + (string1 == string3));      // false
        System.out.println("string1.equals(string3): " + string1.equals(string3)); // true
    }
}
