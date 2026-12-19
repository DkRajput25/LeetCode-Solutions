class Solution {
    public int characterReplacement(String s, int k) {
       int start = 0;
       int end =0;
       int len = 0;
    //    int n=k;
       HashMap<Character, Integer> h = new HashMap<>();
       while(end<s.length()){
            char ch = s.charAt(end);
            h.put(ch,h.getOrDefault(ch,0)+1);
            
            int freq = Collections.max(h.values());
            while(end-start+1-freq >k){

                h.put(s.charAt(start),h.get(s.charAt(start))-1);
                start++;
                freq = Collections.max(h.values());
            }
            len = Math.max(len,end-start+1);
            end++;
       }
       return len;
    }
}