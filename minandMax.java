public class minandMax{
    public static int minmaxsum(int[] nums){
        int min = nums[0];
        int max = nums[0];
        

        for(int i =1; i < nums.length;i++){
            if(nums[i]<min){
                min = nums[i];
            }
            if(nums[i] > max){
                max = nums[i];
            }
        }
        return max+min;
    }

    public static void main(String[] args){
        int[] nums = {1,3,5,7,8};
        System.out.println(minmaxsum(nums)); 
    }
}