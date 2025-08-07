package org.example;

public class StringLab {

    public static void main(String[] args) {
        System.out.println("--- Exercise 1: length() - Finding the String's Size ---");
        runExercise1();
        System.out.println("\n--- Exercise 2: charAt() - Accessing a Character ---");
        runExercise2();
        System.out.println("\n--- Exercise 3: substring() - Extracting a Part of a String ---");
        runExercise3();
        System.out.println("\n--- Exercise 4: toUpperCase() and toLowerCase() - Changing Case ---");
        runExercise4();
        System.out.println("\n--- Exercise 5: indexOf() - Finding a Character or Substring ---");
        runExercise5();
        System.out.println("\n--- Exercise 6: equals() vs. equalsIgnoreCase() - Comparing Strings ---");
        runExercise6();
        System.out.println("\n--- Exercise 7: replace() - Replacing Characters ---");
        runExercise7();
        System.out.println("\n--- Exercise 8: trim() - Removing Whitespace ---");
        runExercise8();
    }

    public static void runExercise1() {
        String greeting = "Hello, Cadets!";
        int length = greeting.length();
        System.out.println("The length of the string is: " + length);
    }

    public static void runExercise2() {
        String message = "Keep learning!";
        char character = message.charAt(5);
        System.out.println("The character at index 5 is: " + character);
    }

    public static void runExercise3() {
        String statement = "Java is powerful.";
        String part = statement.substring(5, 7);
        System.out.println("The extracted substring is: " + part);
        //again this is similar to the earlier lab where the 2nd number in the defined range is not included, therefore the substring is "is"
    }

    public static void runExercise4() {
        String mixedCase = "This Is A Test";
        String upper = mixedCase.toUpperCase();
        String lower = mixedCase.toLowerCase();
        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
    }

    public static void runExercise5() {
        String sentence = "The quick brown fox jumps over the lazy dog.";
        int indexOfFox = sentence.indexOf("fox");
        int indexOfZ = sentence.indexOf('z');
        int indexOfCat = sentence.indexOf("cat");
        System.out.println("Index of 'fox': " + indexOfFox);
        System.out.println("Index of 'z': " + indexOfZ);
        System.out.println("Index of 'cat': " + indexOfCat);
        //the index being returned is the index where the first character of the substring match lies.
    }

    public static void runExercise6() {
        String str1 = "Java";
        String str2 = "java";
        String str3 = "Java";

        boolean isEqual1 = str1.equals(str2);
        boolean isEqual2 = str1.equals(str3);
        boolean isEqualIgnoreCase = str1.equalsIgnoreCase(str2);

        System.out.println("\"Java\".equals(\"java\"): " + isEqual1);
        System.out.println("\"Java\".equals(\"Java\"): " + isEqual2);
        System.out.println("\"Java\".equalsIgnoreCase(\"java\"): " + isEqualIgnoreCase);
    }

    public static void runExercise7() {
        String original = "I like cats. Cats are cute.";
        String replaced = original.replace("cats", "dogs");
        System.out.println("Original: " + original);
        System.out.println("Replaced: " + replaced);
        //replacing is case-sensitive, but I like cats and dislike dogs.
    }

    public static void runExercise8() {
        String padded = "   Lots of spaces   ";
        String trimmed = padded.trim();
        System.out.println("Padded string length: " + padded.length());
        System.out.println("Trimmed string: '" + trimmed + "'");
        System.out.println("Trimmed string length: " + trimmed.length());
        //trim() removes trailing and leading whitespaces.
    }
}