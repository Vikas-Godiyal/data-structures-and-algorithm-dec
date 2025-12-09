package DataStructure_java_dsa;
import java.util.*;


public class revrse_string {
//    public static void main(String[] args) {
//        String str = "Hello";
//
//        char[] chars = str.toCharArray(); // convert to char array
//        int start = 0;
//        int end = chars.length - 1;
//
//          while (start < end) {
//            // Swap characters
//            char temp = chars[start];
//            chars[start] = chars[end];
//            chars[end] = temp;
//
//            start++;
//            end--;
//        }
//
//        String reversed = new String(chars);
//        System.out.println("Reversed String: " + reversed);
//        System.out.println(" reversed array is printed ");
//    }


//    another method for reverse string

    public static void main(String[] args) {
        String sentence = "Hello World";

        String[] words = sentence.split(" "); // split sentence into words
        String result = "";

        for (String word : words) {
            String reversedWord = "";

            // Reverse the word using a loop
            for (int i = word.length() - 1; i >= 0; i--) {
                reversedWord += word.charAt(i);
            }

            result += reversedWord + " "; // add space after each word
        }

        System.out.println("Reversed sentence: " + result.trim());


//        my code
    }

}


//    my code


