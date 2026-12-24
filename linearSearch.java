
import java.util.*;

public class linearSearch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a size of an array:- ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        System.out.println("Enter the elements: ");
        for (int idx = 0; idx < arr.length; idx++) {
            arr[idx] = sc.nextInt();
        }
        System.out.println("Enter a number to search: ");
        int x = sc.nextInt();
        for (int idx = 0; idx < arr.length; idx++) {
            if (arr[idx] == x) {
                System.out.print("Number " + x + "found at index " + idx);
            }
        }
    }
}
//Time complexity is big of n and space complexity is constant.
