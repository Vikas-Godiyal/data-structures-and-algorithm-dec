package DataStructure_java_dsa;

public class primeNumber_1_To_100 {
    public static void main(String[] args) {
        int n = 100; // print prime numbers till 100

        System.out.println("Prime numbers from 1 to " + n + " are:");

        // Loop through numbers from 2 to 100
        for (int i = 2; i <= n; i++) {
            boolean isPrime = true; // we assume i is prime

            // check if i is divisible by any smaller number
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) { // if i divides evenly by j
                    isPrime = false; // not prime
                    break; // stop checking further
                }
            }

            // if isPrime is still true, then it's a prime number
            if (isPrime)
                System.out.print(i + " ");
        }
    }
}
