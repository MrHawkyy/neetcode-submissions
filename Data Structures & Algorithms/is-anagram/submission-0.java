class Solution {
    public boolean isAnagram(String s, String t) {
        char[] s_chararray, t_chararray;
        s_chararray = s.toCharArray();
        t_chararray = t.toCharArray();
        if(s_chararray.length != t_chararray.length) {
            return false;
        }
        Arrays.sort(s_chararray); Arrays.sort(t_chararray);
        return Arrays.equals(s_chararray, t_chararray);
    }
}
