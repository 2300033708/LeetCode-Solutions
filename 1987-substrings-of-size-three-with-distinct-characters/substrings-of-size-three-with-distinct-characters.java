class Solution {
    public int countGoodSubstrings(String s) {
        HashMap<Character,Integer> hm = new HashMap<>();
        int l = 0;
        int n = s.length();
        int ans = 0;
        int sl = 3;
        for(int r = 0; r < n; r++){
            char ch = s.charAt(r);
            hm.put(ch , hm.getOrDefault(ch,0)+1);
            if(r - l == sl){
                char pch = s.charAt(l);
                hm.put(pch,hm.get(pch)-1);
            
            if(hm.get(pch) == 0){
                hm.remove(pch);
            }
            l++;
        }
        if(hm.size() == sl){
            ans += 1;
        }
        }
        return ans;
    } }