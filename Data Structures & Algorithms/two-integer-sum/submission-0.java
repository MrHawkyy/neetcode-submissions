class Solution {
    public int[] twoSum(int[] nums, int target) {
        // array of ints nums, return a pair of indexes that add to the target but do not equal eachother
        int i, j;
        HashMap<Integer, Integer> pair = new HashMap<>();
        int difference;
        // iterate through nums with index i
        for(i = 0; i < nums.length; i++){
            difference = target - nums[i];
            if(pair.containsKey(difference)) {
                j = pair.get(difference);
                return new int[] {j, i};
            }
            pair.put(nums[i], i);
        }
        return new int[] {0,0};
    }
}
