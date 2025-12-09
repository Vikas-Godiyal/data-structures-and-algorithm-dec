package DataStructure_java_dsa;

public class second_largest_element {
    public static void main(String[] args) {
        int arr[] = {10, 5, 20, 8, 15};

        // Step 1: Initialize
        int firstLargest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        // Step 2: Loop through array
        for (int num : arr)  // for(int i=0;i<arr.length;i++)
        {
            if (num > firstLargest) {
                secondLargest = firstLargest;  // previous largest becomes 2nd largest
                firstLargest = num;             // update new largest
            }
            else if (num > secondLargest && num != firstLargest) {
                secondLargest = num;
            }
        }

        System.out.println("Largest element: " + firstLargest);
        System.out.println("Second largest element: " + secondLargest);
    }
}
