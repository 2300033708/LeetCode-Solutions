class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int lo = 0;
        int hi = m;
        int half = (m + n + 1) / 2;

        while (lo <= hi) {
            int i = (lo + hi) / 2;
            int j = half - i;

            long l1 = (i == 0) ? Long.MIN_VALUE : nums1[i - 1];
            long r1 = (i == m) ? Long.MAX_VALUE : nums1[i];
            long l2 = (j == 0) ? Long.MIN_VALUE : nums2[j - 1];
            long r2 = (j == n) ? Long.MAX_VALUE : nums2[j];

            if (l1 <= r2 && l2 <= r1) {
                if ((m + n) % 2 == 1) {
                    return (double) Math.max(l1, l2);
                }
                return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
            }

            if (l1 > r2) {
                hi = i - 1;
            } else {
                lo = i + 1;
            }
        }

        return 0.0;
    }
}