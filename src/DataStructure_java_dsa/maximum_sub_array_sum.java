package DataStructure_java_dsa;

public class maximum_sub_array_sum {
    public static void main(String[] args) {
        int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int maxSum = Integer.MIN_VALUE; // store max sum
        int currentSum = 0;

        for (int num : arr) {
            currentSum += num;// currentSum = currentSum + num // 0+-2=-2
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
            if (currentSum < 0) {
                currentSum = 0; // reset if sum becomes negative
            }
        }

        System.out.println("Maximum Subarray Sum = " + maxSum);
    }
}



//array
//max sum=integer.min vakue
//current sum 0
//for  int num : arr
// current sum = current sum + num
//
//if current sum > max current sum
// max sum = currrent sum
//if current <0
//current sum 0;
// sout  print max