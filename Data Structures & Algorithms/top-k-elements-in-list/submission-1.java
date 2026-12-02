class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        
        for(int num : nums){
            map.merge(num , 1 , Integer :: sum);
        }
       
        ArrayList<Integer> list = new ArrayList<>(map.keySet());
        list.sort((a,b) -> map.get(b) - map.get(a) );

        int[] res = new int[k];
        for(int i=0;i<k;i++){
            res[i] = list.get(i);
        }
        return res;
    }
}
