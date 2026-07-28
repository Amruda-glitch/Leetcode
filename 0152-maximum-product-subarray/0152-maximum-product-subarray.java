class Solution {
    public int maxProduct(int[] nums) {
        int gp = nums[0];
        int mx = nums[0];
        int mn = nums[0];

        for (int i=1;i<nums.length;i++){
            int current = nums[i];
            if(current<0){
            int temp = mx;
            mx = mn;
            mn = temp;
            }
        mx = Math.max(current, mx * current);
        mn = Math.min(current, mn * current);
        gp = Math.max(gp,mx);
        }
        return gp;
    }
}