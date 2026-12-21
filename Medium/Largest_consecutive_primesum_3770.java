import java.util.Arrays;
class Largest_consecutive_primesum_3770{
    static int prime_sum(int n){
        boolean[] prime=new boolean[n+1];
        Arrays.fill(prime,true);
        prime[0]=false;
        prime[1]=false;
        for(int multiples=2;multiples*multiples<=n;multiples++){
            if(prime[multiples]){
                for(int j=multiples*multiples;j<=n;j+=multiples){
                    prime[j]=false;
                }
            }
            
        }
        int sum=0;
        int ans=0;
        for(int i=2;i<=n;i++){
            if(prime[i]){
                sum+=i;
                if(sum>ans && sum<=n && prime[sum]){
                    ans=sum;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args){

        //Testcase 1
        int n1=20;
        System.out.println(prime_sum(n1));

        //Testcase 2
        int n2=2;
        System.out.println(prime_sum(n2));

        //Testcase 3
        int n3=15;
        System.out.println(prime_sum(n3));

    }
}

//Solved date:21-20-2026
//Problem:This problem is based on Finding the largest Prime number which is the sum of the Consecutive prime numbers that is less than or equal to n.
//The important key point of the problem is the final answer must be an prime number
//Problem Link:https://leetcode.com/problems/largest-prime-from-consecutive-prime-sum/description/




