class Base7_504{
    public static String convertToBase7(int num) {
        int base7=0;
        int p=1;
        while(num!=0){
            base7=num%7*p+base7;
            num/=7;
            p*=10;

        }
        return String.valueOf(base7);
    }


    public static void main(String[] args){
       //Testcase 1;
       System.out.println(convertToBase7(100));

       //Testcase 2;
         System.out.println(convertToBase7(-7));
    }
}




//problem link: https://leetcode.com/problems/base-7/
//Solved date:17-12-2026

//This problem is based on converting a given integer to its base 7 representation. 
// The function `convertToBase7` takes an integer input and converts it to a string representing the number in base 7. 
// The main method includes test cases to demonstrate the functionality of the conversion method.


//This also represents a number integration and disintegration
