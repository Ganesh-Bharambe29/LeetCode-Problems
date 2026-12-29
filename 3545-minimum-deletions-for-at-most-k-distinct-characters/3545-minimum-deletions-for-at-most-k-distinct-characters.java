class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        List<Integer> count = new ArrayList<>(map.values());

        Collections.sort(count);

        int d = map.size() - k;

        if (d <= 0)
            return 0;

        int ans = 0;

        for (int i = 0; i < d; i++) {
            ans += count.get(i);
        }

        return ans;
    }
}