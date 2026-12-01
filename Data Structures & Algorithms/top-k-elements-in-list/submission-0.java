class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> frequency = new HashMap<>();
        List<Integer>[] counts = new List[nums.length + 1];
        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }
        
        for(Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            int n = entry.getKey();
            int c = entry.getValue();
            if(counts[c] == null) {
                counts[c] = new ArrayList<>();
            }
            counts[c].add(n);
        }
        int[] result = new int[k];
        int index = 0;
        for (int i = counts.length - 1; i >= 0; i--) {
            if(counts[i] != null) {
                for(int num : counts[i]) {
                    result[index] = num;
                    index++;
                    if(index == k) {
                        return result;
                    }
                }
            }
        }
        return result;
        // remember return k times most frequent elements
        // put the number, for how many times its occured
    }
}
