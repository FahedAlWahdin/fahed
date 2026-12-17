package homework.h12;

// advanced
// https://leetcode.com/problems/relative-sort-array/
public class T2 {
    static class Solution {
        public int[] relativeSortArray(int[] arr1, int[] arr2) {
            // Масив для підрахунку частоти кожного числа (від 0 до 1000)
            int[] count = new int[1001];
            for (int num : arr1) {
                count[num]++;
            }

            int[] result = new int[arr1.length];
            int index = 0;

            // 1. Додаємо елементи з arr2 у порядку їх появи в arr2
            for (int num : arr2) {
                while (count[num] > 0) {
                    result[index++] = num;
                    count[num]--;
                }
            }

            // 2. Додаємо решту елементів у зростаючому порядку
            for (int i = 0; i < count.length; i++) {
                while (count[i] > 0) {
                    result[index++] = i;
                    count[i]--;
                }
            }

            return result;
        }
    }
}
