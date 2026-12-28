class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groupAnagramsMap = new HashMap<>();

        for(String str: strs) {
            int[] alpha = new int[26];

            for(int i=0;i<str.length();i++) {
                alpha[(int) str.charAt(i) - 97]++;
            }
            
            String alphaStr = Arrays.stream(alpha)
                      .mapToObj(String::valueOf)
                      .collect(Collectors.joining(",")); 
            if(!groupAnagramsMap.containsKey(alphaStr)) {
                groupAnagramsMap.put(alphaStr, new ArrayList<>());
            }
            groupAnagramsMap.get(alphaStr).add(str);
        }

        return new ArrayList<>(groupAnagramsMap.values());
    }
}
