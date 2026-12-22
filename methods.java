


public class methods{
    public static void printName(){
        System.out.println("Hello, my name is Akshita." );
    }
    public static double average(int a, int b){
        int avg= (a+b)/2;
        return avg;
        }
    public static int sumOfOdds(int n){
        int sum=0;
        for(int i=0; i<=n; i++){
            if(i%2!=0){
            sum += i;
            }
        }
        return sum;
    }

    public static double circle(int r){
        double pi=3.14;
        return 2*pi*r;
    }

    public static void toVote(int age){
        if(age>18)
        System.out.println("Eligible to vote");
        else
        System.out.println("Not Eligible");
    }

    public static void infiniteLoop(int num){
        int i=0;
        do { 
            System.out.println(i);
            i++;
        } while (i<=num);
    }

    public static void userWishes(int x, int y){
        int positive=0;
        int negative=0;
        int zero=0;
        int smallest= (x<y)?x:y;
        int largest= (x>y)?x:y;
        for(int i=smallest; i<=largest; i++){
            if(i>0){
                positive++;
            }
            else if(i==0){
                zero++;
            }
            else{
                negative++;
            }
         }
         System.out.println(positive);
         System.out.println(zero);
         System.out.println(negative);
    } 

    public static void main(String[] args) {
        printName();
        System.out.println(average(9, 9));
        System.out.println(sumOfOdds(50));
        System.out.println(circle(10));
        toVote(80);
        infiniteLoop(9);
        userWishes(-3, 3);

    }
}

