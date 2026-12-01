class Solution {
    public boolean isPalindrome(String s) {
        // Strip non-alphanumeric characters and normalize case first
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
        char[] s_chars = s.toCharArray();
        int j = s_chars.length - 1; // Fix 1: start at last valid index
        int true_counter = 0;

        for (int i = 0; i < s_chars.length; i++) { // Fix 2: '<' instead of '!='
            if (s_chars[i] == s_chars[j]) {
                true_counter++;
            }
            j--;
        }

        // Fix 3: removed unused even_length; every index (including middle) matches on a palindrome
        return true_counter == s_chars.length;
    }
}