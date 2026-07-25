class Solution {
    public int maxArea(int[] height) {
        int l=0,r=height.length-1;
        int res=0;
        while(l<=r){
            int wc=Math.min(height[l],height[r])*(r-l);
            res=Math.max(res,wc);

            if(height[l]<height[r]) l++;
            else r--;
        }
        return res;
    }
}