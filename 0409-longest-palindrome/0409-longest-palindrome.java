class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int ans = 0;

        for (int count : map.values()) {
            ans += (count / 2) * 2;
        }

        for (int count : map.values()) {
            if (count % 2 == 1) {
                ans++;
                break;
            }
        }

        return ans;
    }
}