public class fibonacci{
    public static void fib(int n){
        int x=0, y=1;
        for(int i=2; i<=n; i++){
            int sum = x+y;
            x=y;
            y=sum;
            System.out.print(x + " ");
        }
    }
    public static void main(String[] args){
        fib(29);
    }
}