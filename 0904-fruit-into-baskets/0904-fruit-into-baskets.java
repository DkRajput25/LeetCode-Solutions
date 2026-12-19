class Solution {
    public int totalFruit(int[] fruits) {
        int start = 0;
        int end = 0;
        int len = 0;
        HashMap<Integer, Integer> h = new HashMap<>();
        while(end<fruits.length){
            h.put(fruits[end],h.getOrDefault(fruits[end], 0) + 1);

            while(h.size()>2){
                h.put(fruits[start],h.get(fruits[start])-1);
                if(h.get(fruits[start])==0){
                    h.remove(fruits[start]);
                }
                start++;
            }

            len = Math.max(len, end - start + 1);
            end++;
        }
        
        return len;
    }
}