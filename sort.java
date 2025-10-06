import java.util.Arrays;

public class sort {
    public static int[] bubble(int[] nums){
        for(int i=0;i<nums.length-1;i++){
            for(int j =0;j<nums.length-1-i;j++){
                if(nums[j] > nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;

                }
            }
        }

        return nums;
    }

    public static int[] selection(int[] nums){
        for (int i = 0; i < nums.length-1;i++)
        {
           int minindex = i;

           for(int j = i +1;j<nums.length;j++){
            if(nums[j] < nums[minindex]){
                minindex = j;
            }
           }

           int temp = nums[i];
           nums[i] = nums[minindex];
           nums[minindex] = temp;

        }

        return nums;
    }

    public static void main(String[] args){
        int[] sorted = {5,3,8,4,2};

        long start1 = System.nanoTime();
        int[] fixed = bubble(sorted);
        long end1 = System.nanoTime();
        System.out.println("Bubble Sort time: " + (end1 - start1) + " ns");

        long start2 = System.nanoTime();
        int[] selection = selection(sorted);
        long end2 = System.nanoTime();
        System.out.println("Selection Sort time: " + (end2 - start2) + " ns");


        System.out.println(Arrays.toString(fixed)); 
        System.out.println(Arrays.toString(selection));
    }
}
