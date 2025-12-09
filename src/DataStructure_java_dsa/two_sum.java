package DataStructure_java_dsa;

public class two_sum {
    //more problem in 2 sum

    public static void main(String[] args) {
        int arr[] = {2, 7, 11, 15};
        int target = 9;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Indices: " + i + ", " + j);
                    System.out.print("Numbers: " + arr[i] + ", " + arr[j]);
                }
            }
        }
    }

}
