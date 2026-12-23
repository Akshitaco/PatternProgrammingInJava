/*
 public class minMax {

    public static void main(String[] args) {
        int nums[] = {90, 39, 49, 48, 565, 47};
        int max = nums[0];
        int min = nums[0];
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
            min = Math.min(min, nums[i]);
        }
        System.out.println(max);
        System.out.println(min);
    }
}
*/
public class minMax{
    public static void main(String[] args) {
        int[] nums = {90, 39, 49, 48, 565, 47};

        if (nums.length == 0) {
            System.out.println("Array is empty.");
            return;
        }

        int max = nums[0];
        int min = nums[0];

        for (int num : nums) {
            max = Math.max(max, num);
            min = Math.min(min, num);
        }
        

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }
}
