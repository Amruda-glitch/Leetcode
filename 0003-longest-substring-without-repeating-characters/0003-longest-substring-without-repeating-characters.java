class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int l = 0;
        HashSet <Character> ch = new HashSet<>();
        for (int r = 0; r<s.length();r++){
            while(ch.contains(s.charAt(r))){
                ch.remove(s.charAt(l));
                l++;
            }
            ch.add(s.charAt(r));
            max = Math.max(max,r-l+1);
        }
        return max;
    }
}