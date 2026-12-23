//Take a matrix as an input from the user. Search for a given number x and print the indices at which it occurs.
import java.util.*;
public class for2Darrays{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows");
        int rows=sc.nextInt();
        System.out.println("Enter number of columns");
        int cols=sc.nextInt();
        int nums[][]= new int[rows][cols];
        System.out.println("Enter elements");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                nums[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter a number to search");
        int x = sc.nextInt();
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(nums[i][j]==x){
                    System.out.print(i + " " + j);
                }
            }
            System.out.println();
        }
    }
}