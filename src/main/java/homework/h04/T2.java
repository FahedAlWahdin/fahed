package homework.h04;

// advanced
// https://leetcode.com/problems/number-complement/
public class T2 {
    static class Solution {
        public int findComplement(int num) {
            int mask = ~0;
            while ((num & mask) != 0) {
                mask <<= 1;
            }
            return num ^ ~mask;
        }
    }
}
