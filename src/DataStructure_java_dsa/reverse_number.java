package DataStructure_java_dsa;

public class reverse_number {

    public static void main(String[] args) {



        int a= 123;
        int rev =0;


//        for (int i=;i>=0;i--)
             while (a!=0)
            {
           rev = rev*10 + a%10;
             a=a/10;

            }

        System.out.println(rev);

//it is same for palindromic logic

    }
}


