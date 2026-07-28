class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxSum=nums[0];
        int minSum=nums[0];
        int currentMax=0;
        int currentMin=0;
        int total = 0;

        for (int i:nums){
            currentMax=Math.max(i,currentMax+i);
            maxSum=Math.max(maxSum,currentMax);
            currentMin=Math.min(i,currentMin+i);
            minSum=Math.min(minSum,currentMin);

            total +=i;
        }
        if(maxSum<0){
            return maxSum;
        }
        return Math.max(maxSum,total-minSum);
        
    }
}