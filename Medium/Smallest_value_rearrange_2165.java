class Smallest_value_rearrange_2165{
    public static long rearrange(long num){
        int[] frequency=new int[10];
        long copynum=num;
        while(copynum!=0){
            int digit=(int)Math.abs(copynum%10);
            frequency[digit]++;
            copynum/=10;
        }
        long ans=0;
        int power=10;
        if(num>0){
            if(frequency[0]==0){
                for(int i=1;i<10;i++){
                    while(frequency[i]>0){
                        ans=ans*power+i;
                        frequency[i]--;
                        
                    }
                }}
            else{
                for(int i=1;i<10;i++){
                    if(frequency[i]>0){
                        ans=ans*power+i;
                        frequency[i]--;
                        break;
                        
                    }
                }
                for(int i=0;i<10;i++){
                    while(frequency[i]>0){
                        ans=ans*power+i;
                        frequency[i]--;
                    }
                }
            }
        }
        else if(num<0){
            for(int i=9;i>=0;i--){
                while(frequency[i]>0){
                    ans=ans*power+i;
                    frequency[i]--;
                }
            }
            ans=-ans;
        }
        return ans;
    }
    public static void main(String[] args){

        //Test case 1
        long num1=310;
        System.out.println(rearrange(num1)); // Output: 103

        //Test case 2
        long num2=-7605;
        System.out.println(rearrange(num2)); // Output: -7650

    }
}