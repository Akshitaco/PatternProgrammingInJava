
public class reverse {

    public static void main(String[] args) {
        int[] num = {1, 2, 3, 4, 5};
        int[] reversed = new int[num.length];

        for (int i = num.length - 1, j = 0; i >= 0; i--, j++) { //both i and j will move simultaneously
            reversed[j] = num[i];
        }
        for (int j = 0; j < reversed.length; j++) {
            System.out.print(reversed[j] + " ");
        }
    }
}
