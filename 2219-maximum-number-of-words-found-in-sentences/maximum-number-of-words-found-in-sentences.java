class Solution {
    public int mostWordsFound(String[] sentences) {
      int ans = 0;
      int n = sentences.length;
      for(int i = 0; i < n; i++){
        String s = sentences[i]; int temp = 1;
        for(int j = 0; j < s.length(); j++){
           if(s.charAt(j) == ' '){
            temp++;
           }
        }
        ans = Math.max(ans,temp);
      }  
      return ans;
    }}