class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();

        for(String str: strs) {
            int[] alpha = new int[26];

            for(char c : str.toCharArray()) {
                alpha[c - 'a']++;
            }
            
            String alphaStr = Arrays.toString(alpha);
            res.putIfAbsent(alphaStr, new ArrayList<>());
            res.get(alphaStr).add(str);
        }

        return new ArrayList<>(res.values());
    }
}
