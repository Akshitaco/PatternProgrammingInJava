public class GCD{
    public static int gcd(int a, int b){
        while(b!=0){
            int temp=b; //store original value of b
            b=a%b;      //find remainder
            a=temp;     //store the previous value of b because temp will change as the value of b is changed
        }
        return a;
    }
    public static void main(String[] args){
        System.out.println(gcd(40, 30));
    }
}