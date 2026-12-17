package homework.h14;

// base
// https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/
public class T1 {
    static class Solution {
        public String removeDuplicates(String s) {
            StringBuilder sb = new StringBuilder();

            for (char c : s.toCharArray()) {
                int len = sb.length();
                // Якщо стек не порожній і останній символ дорівнює поточному
                if (len > 0 && sb.charAt(len - 1) == c) {
                    sb.deleteCharAt(len - 1); // Видаляємо дублікат
                } else {
                    sb.append(c); // Додаємо символ
                }
            }

            return sb.toString();
        }
    }
}
