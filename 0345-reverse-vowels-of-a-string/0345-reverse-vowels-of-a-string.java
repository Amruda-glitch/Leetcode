class Solution {
    public String reverseVowels(String s) {
        char[] ch = s.toCharArray(); 
        int l=0;
        int r=s.length()-1;
        while(l<=r){
            char c1=ch[l];
            if(c1 != 'a' && c1 != 'e' && c1 != 'i' && c1 != 'o' && c1 != 'u' &&
            c1 != 'A' && c1 != 'E' && c1 != 'I' && c1 != 'O' && c1 != 'U'){
                l++;
                continue;
            }
            char c2=ch[r];
            if(c2 != 'a' && c2 != 'e' && c2 != 'i' && c2 != 'o' && c2 != 'u' &&
            c2 != 'A' && c2 != 'E' && c2 != 'I' && c2 != 'O' && c2 != 'U'){
                r--;
                continue;
            }
            char temp = ch[l];
            ch[l] = ch[r];
            ch[r] = temp;
            l++;
            r--;
        }
        return new String(ch);
    }
}