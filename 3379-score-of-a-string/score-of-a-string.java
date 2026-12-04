class Solution {
    public int scoreOfString(String s) {
        int ans = 0;
        for(int i = 0; i < s.length() - 1; i++){
            int a = i;
            int b = i + 1;
            char p = s.charAt(a);
            char q = s.charAt(b);
            int aascii = p;
            int bascii = q;
            int temp = Math.abs(p - q);
            ans = ans + temp;
        }

             return ans;
    
    } }