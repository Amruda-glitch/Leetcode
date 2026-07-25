class Solution {
    public int numDifferentIntegers(String word) {
        HashSet<String> set = new HashSet<>();
        int l = 0;
        while (l < word.length()) {
            while (l < word.length() && Character.isAlphabetic(word.charAt(l))) {
                l++;
            }
            if (l == word.length())
                break;
            String str = "";
            while (l < word.length() && Character.isDigit(word.charAt(l))) {
                str+=word.charAt(l);
                l++;
            }
            String res = "";
            int m = 0;

            while (m < str.length() - 1 && str.charAt(m) == '0') {
                m++;
            }
            while (m < str.length()) {
                res += str.charAt(m);
                m++;
            }
            set.add(res);
        }
        return set.size();
    }
}