package homework.h13;

// base
// https://leetcode.com/problems/first-bad-version/
public class T1 {
    // Заглушка замість класу, який надає LeetCode
    static class VersionControl {
        boolean isBadVersion(int version) {
            return version >= 4; // для прикладу перша зіпсована версія: 4
        }
    }

    static class Solution extends VersionControl {
        public int firstBadVersion(int n) {
            int left = 1;
            int right = n;

            while (left < right) {
                int mid = left + (right - left) / 2;

                if (isBadVersion(mid)) {
                    // Якщо mid зіпсована, перша зіпсована версія
                    // лежить під індексом mid або лівіше
                    right = mid;
                } else {
                    // Якщо mid хороша, перша зіпсована знаходиться строго правіше
                    left = mid + 1;
                }
            }

            return left;
        }
    }
}
