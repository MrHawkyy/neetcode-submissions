class Solution {
    public int search(int[] nums, int target) {
        int lhs, rhs, mid;
        lhs = 0; rhs = nums.length - 1;
        while(lhs <= rhs) {
            mid = ((lhs + rhs) / 2);
            if (nums[mid] > target) {
                rhs = mid - 1;
            }
            else if (nums[mid] < target) {
                lhs = mid + 1;
            }
            else {
                return mid;
            }
        }
        return -1;
    }
}
