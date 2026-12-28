class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groupAnagramsMap = new HashMap<>();
        int[] alpha = new int[26];

        for(String str: strs) {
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

            Arrays.fill(alpha, 0);
        }

        return new ArrayList<>(groupAnagramsMap.values());
    }
}
