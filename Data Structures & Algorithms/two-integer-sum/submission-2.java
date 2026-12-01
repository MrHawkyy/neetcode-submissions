class Solution {
    public int[] twoSum(int[] nums, int target) {
        Integer i, j, difference;
        HashMap<Integer, Integer> pair = new HashMap<>();
        for(i = 0; i < nums.length; i++) {
            j = pair.get(target - nums[i]);
            if(j != null) {
                return new int[] {j, i};
            }
            pair.put(nums[i], i);
        }
        return new int[] {0, 0};
    }
}