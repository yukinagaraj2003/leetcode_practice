public class MaxSubArray {
    public int sum(int[] nums) {
        int currentsum=0;
        int max=nums[0];
        for(int sub:nums){
            currentsum+=sub;
            max=Math.max(max,currentsum);
            if(currentsum<0){
                currentsum=0;
            }
        }return max;

    }
    public static void main(String[] args) {
        MaxSubArray maxSubArray = new MaxSubArray();
        int []nums={-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(maxSubArray.sum(nums));

    }
}
