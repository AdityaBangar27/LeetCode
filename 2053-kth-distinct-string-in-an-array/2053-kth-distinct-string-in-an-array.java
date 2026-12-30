class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();

        for(String w : arr){
            if(!map.containsKey(w)){
                map.put(w,1);
            }else{
                map.put(w,map.get(w)+1);
            }
        }
        int count = 0;
        for(String w : arr){
            if(map.get(w) == 1){
                count++;
            }
            if(count == k){
                return w;
            }
        }
        return "";
    }
}