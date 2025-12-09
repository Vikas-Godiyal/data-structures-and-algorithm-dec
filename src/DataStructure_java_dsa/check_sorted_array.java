package DataStructure_java_dsa;

public class check_sorted_array {
    public static void main(String[] args) {
        int [] a = {2,3,4,5,6};
        boolean is_sorted = true;
        for(int i=0;i<a.length-1;i++)
        {
            if (a[i]>a[i+1])
            {
                is_sorted = false;
                break;

            }

        }
        if(is_sorted)
        {
            System.out.println("array is sorted in ascending order");
        }
        else {
            System.out.println("array is not sorted in ascending order");
        }

    }
}
