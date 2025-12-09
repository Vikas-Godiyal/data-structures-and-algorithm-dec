package DataStructure_java_dsa;
import java.util.*;


public class factorialNumber {

    public static void main(String[] args) {
//        int n = 5;

//usre defined or default
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        System.out.println("enter the factoral of number ");
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial of " + n + " is: " + fact);
    }
}
