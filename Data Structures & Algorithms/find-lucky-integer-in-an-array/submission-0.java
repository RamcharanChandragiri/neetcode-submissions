class Solution {
    public int findLucky(int[] arr) {
        // Since 1 <= arr[i] <= 500, a size-501 array tracks frequencies 1..500
        int[] freq = new int[501];

        for (int num : arr) {
            freq[num]++;
        }

        // Iterate downward from 500 so the first match is guaranteed to be the largest
        for (int val = 500; val >= 1; val--) {
            if (freq[val] == val) {
                return val;
            }
        }

        return -1;
    }
}