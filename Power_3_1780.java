class Power_3_1780{
    static boolean power(int n){
        int base=0;
        int power=1;
        while(n!=0){
            int digit=n%3;
            if(digit==0 || digit==1){
                base=digit*power+base;
                n/=3;
                power*=10;
            }
            else{
                return false;
            }

        }
        return true;
    }
    public static void main(String[] args){

        //Testcase 1;
        System.out.println(power(12));

        //Testcase 2;
        System.out.println(power(91));

        //Testcase 3;
        System.out.println(power(21));

    }
}



//Problem Statement: Given an integer n, return true if it can be expressed as a sum of distinct powers of three. Otherwise, return false. An integer y is a power of three if there exists an integer x such that y == 3x.
//Prolbem Link: https://leetcode.com/problems/check-if-number-is-a-sum-of-powers-of-three/description/
//Solved date:19/12/2026



//This program checks whether a given number can be expressed as a sum of distinct powers of 3. 
// It does this by converting the number into base 3 and checking if all digits are either 0 or 1.
//  If any digit is 2, it returns false, indicating that the number cannot be expressed as a sum of distinct powers of 3.

