class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        Map<Integer, Integer> frq = new HashMap<>();
        int count = 1 ;

        for(int i = 1 ; i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                count++;
            }else{
                frq.put(nums[i-1],count);
                count = 1;
            }
        }
        frq.put(nums[nums.length-1], count);

        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(frq.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = list.get(i).getKey();
        }

        return result;

    }
}
