class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int globalMax = 0;
        int globalMin = 0;
        int currentMax = 0;
        int currentMin = 0;

        for (int i : nums){
            currentMax=Math.max(i,currentMax+i);
            globalMax=Math.max(globalMax,currentMax);

            currentMin=Math.min(i,currentMin+i);
            globalMin=Math.min(globalMin,currentMin);
        }
        return Math.max(Math.abs(globalMin), Math.abs(globalMax));
    }
}