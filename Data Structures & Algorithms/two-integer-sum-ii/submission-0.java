class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int lhs = 0;
        int rhs = numbers.length - 1;
        for(int i = 0; i < numbers.length; i++) {
            if((numbers[lhs] + numbers[rhs]) > target) {
                rhs--;
            }
            else if((numbers[lhs] + numbers[rhs] < target)) {
                lhs++;
            }
            else if (numbers[lhs] + numbers[rhs] == target) {
                return new int[] {lhs + 1, rhs + 1};
            }
            else if (lhs >= rhs) {
                return new int[] {};
            }
        }
        return new int[] {};
    }
}
