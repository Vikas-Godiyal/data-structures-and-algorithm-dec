package DataStructure_java_dsa;
//this is method over loading example
 class polymorphismExample {

     int add(int a, int b) {
         return a + b;
     }

     // Add three integers
     int add(int a, int b, int c) {
         return a + b + c;
     }

     // Add two double numbers
     double add(double a, double b) {
         return a + b;
     }

     public static void main(String[] args) {
         polymorphismExample calc = new polymorphismExample();

         System.out.println(calc.add(2, 3));        // 5
         System.out.println(calc.add(2, 3, 4));     // 9
         System.out.println(calc.add(2.5, 3.5));    // 6.0
     }
 }