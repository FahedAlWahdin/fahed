//https://leetcode.com/problems/number-complement/

class Solution {
    public int findComplement(int num) {
        int mask = ~0;
        while ((num & mask) != 0) {
            mask <<= 1;
        }
        return num ^ ~mask;
    }
}
