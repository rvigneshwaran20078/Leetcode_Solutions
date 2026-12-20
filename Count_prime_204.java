import java.util.Arrays;
class Count_prime_204{
    static int countprime(int n){
        if(n<=1){
            return 0;

        }
        boolean[] prime=new boolean[n+1];
        Arrays.fill(prime,true);
        prime[0]=false;
        prime[1]=false;
        for(int i=2;i*i<=n;i++){
            if(prime[i]){
            for(int j=i*i;j<=n;j+=i){
                prime[j]=false;
            }}
        }
        int count=0;
        for(int i=2;i<=n;i++){
            if(prime[i]){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        //Test case1
        int n1=10;
        System.out.println(countprime(n1));

        //Test case2
        int n2=0;
        System.out.println(countprime(n2));

        //Test case3
        int n3=1;
        System.out.println(countprime(n3));

        //Test case4
        int n4=50000;
        System.out.println(countprime(n4));
    }
}


//Solved date:20-12-2026
//Problem: This problem is based on counting the number of prime numbers less than a non-negative number n.
//Problem link: https://leetcode.com/problems/count-primes/description/

//This problem is based on the Sieve of Eratosthenes algorithm, which is an efficient way to find all prime numbers up to a specified integer n.