package DataStructure_java_dsa;
import java.util.*;

public class check_anagram {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        // Convert to lowercase and remove spaces
        str1 = str1.replaceAll(" ", "").toLowerCase();
        str2 = str2.replaceAll(" ", "").toLowerCase();

        // Check length first
        if (str1.length() != str2.length()) {
            System.out.println("Not anagrams");
            return;
        }

        // Convert to char array and sort
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Check equality
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Anagrams");
        } else {
            System.out.println("Not anagrams");
        }
    }
}
