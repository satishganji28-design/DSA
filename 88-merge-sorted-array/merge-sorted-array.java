class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] temp = new int[m + n];

        int k = 0;

        // Copy valid elements of nums1
        for (int i = 0; i < m; i++) {
            temp[k++] = nums1[i];
        }

        // Copy elements of nums2
        for (int i = 0; i < n; i++) {
            temp[k++] = nums2[i];
        }

        // Sort the temporary array
        Arrays.sort(temp);

        // Copy back into nums1
        for (int i = 0; i < m + n; i++) {
            nums1[i] = temp[i];
        }
    }
}