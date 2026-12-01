class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Map each sorted key to a LIST of original words
        HashMap<String, List<String>> repeats = new HashMap<>();

        for (String word : strs) {
            char[] sort_word = word.toCharArray();
            Arrays.sort(sort_word);
            String key_word = new String(sort_word);

            // If key doesn't exist yet, initialize an empty list for it
            if (!repeats.containsKey(key_word)) {
                repeats.put(key_word, new ArrayList<>());
            }
            // Add the current word to that key's list
            repeats.get(key_word).add(word);
        }

        return new ArrayList<>(repeats.values());
    }
}