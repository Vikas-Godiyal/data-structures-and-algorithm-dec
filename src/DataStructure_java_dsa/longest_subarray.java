package DataStructure_java_dsa;
import java.util.*;


public class longest_subarray {
    public static void main(String[] args) {
        String str = "abcabcbb";

        int start = 0;
        int maxLength = 0;
        int maxStart = 0; // to remember start index of max substring
        HashSet<Character> set = new HashSet<>();

        for (int end = 0; end < str.length(); end++) {
            char ch = str.charAt(end);

            // Remove characters from start if duplicate found
            while (set.contains(ch)) {
                set.remove(str.charAt(start));
                start++;
            }

            set.add(ch);

            // Update max length and start index
            if (end - start + 1 > maxLength) {
                maxLength = end - start + 1;
                maxStart = start;
            }
        }

        // Print longest substring
        String longestSubstring = str.substring(maxStart, maxStart + maxLength);
        System.out.println("Longest substring without repeating characters: " + longestSubstring);
        System.out.println("Length = " + maxLength);
    }
}
