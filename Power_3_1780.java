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