class Solution {
    public int findSpecialInteger(int[] arr) {
        int n = arr.length;
        int count = n / 4;
        for (int i = 0; i < n - count; i++) {
            if (arr[i] == arr[i + count]) {
                return arr[i];
            }
        }

        return -1;
    }
}