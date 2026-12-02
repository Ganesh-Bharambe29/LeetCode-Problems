
class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> res = new ArrayList<>();

        res.add(words[0]);

        for(int i = 1; i < words.length; i++) {
            if(!isAnagram(res.get(res.size()-1), words[i])) {
                res.add(words[i]);
            }
        }

        return res;
    }

    private boolean isAnagram(String s, String t) {
        char sArray[] = s.toCharArray();
        char tArray[] = t.toCharArray();

        Arrays.sort(sArray);
        Arrays.sort(tArray);

        return Arrays.equals(sArray, tArray);
    }
}
