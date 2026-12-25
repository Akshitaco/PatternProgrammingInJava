public class bubbleSort{
    public static void sort(int nums[]) {
        //Bubble Sort
        //time complexity=O^2
        for (int i = 0; i < nums.length - 1; i++) {       //CONTROL NUMBER OF PASSES
            for (int j = 0; j < nums.length - 1 - i; j++) {   //COMPARE ADJACENT ELEMENTS 
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
    public static void main(String[] args) {
        int[] nums= {2, 7, 3, 9 , 4, 6};
        sort(nums);
    }

}