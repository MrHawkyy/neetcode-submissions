class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> visit = new HashSet<>();

        while(!visit.contains(n)) {
            visit.add(n);
            n = sumOfSquares(n);

            if(n == 1) {
                return true;
            }
        }
        return false;
    }

    public int sumOfSquares(int n) {
        // 19 % 10 = 9
        // 19 / 10 = 1
        // 1 % 10 = 0
        // 1 / 10 = 0
        int output = 0;
        int digit;
        while(n != 0) {
            digit = n % 10;
            digit = digit * digit;
            output += digit;
            n = n / 10;
        }
        return output;
    }
}
