class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> exists = new HashSet<>();
        for(int i : nums) {
            if(exists.contains(i)) {
                return true;
            }
            else {
                exists.add(i);
            }
        }
        return false;
    }
}