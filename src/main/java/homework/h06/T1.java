package homework.h06;

// base
// https://leetcode.com/problems/valid-anagram/
public class T1 {
    static class Solution {
        public boolean isAnagram(String s, String t) {
            if (s.length() != t.length()) return false;

            int[] counts = new int[26];

            for (int i = 0; i < s.length(); i++) {
                counts[s.charAt(i) - 'a']++;
                counts[t.charAt(i) - 'a']--;
            }

            for (int c : counts) {
                if (c != 0) return false;
            }
            return true;
        }
    }
}
