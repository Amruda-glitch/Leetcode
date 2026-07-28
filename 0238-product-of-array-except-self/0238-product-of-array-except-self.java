class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pref = new int[nums.length];
        int[] suff =new int[nums.length];
        int p = 1;
        for (int i=0;i<nums.length;i++){
            pref[i]=p;
            p*=nums[i];
        }
        int s=1;
        for (int i=nums.length-1;i>=0;i--){
            suff[i]=s;
            s*=nums[i];
        }

        for (int i=0;i<nums.length;i++){
            pref[i] = pref[i] * suff[i];
        }
        return pref;
    }
}