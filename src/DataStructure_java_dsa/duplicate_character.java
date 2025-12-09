package DataStructure_java_dsa;

public class duplicate_character {

    public static void main(String[] args) {
        String str = "programming";
        str = str.toLowerCase(); // ignore uppercase

        System.out.println("Duplicate characters are:");

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            // check if first occurrence index is different from last occurrence
            if (str.indexOf(ch) != str.lastIndexOf(ch)) {
                System.out.print(ch +" "+" ");
            }
        }
    }
}
