
package Java;

public class MedianOfTwoSortedArrays {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Always perform binary search on the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        while (low <= high) {

            int i = (low + high) / 2;
            int j = (m + n + 1) / 2 - i;

            int left1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int right1 = (i == m) ? Integer.MAX_VALUE : nums1[i];

            int left2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int right2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

            // Check whether partition is correct
            if (left1 <= right2 && left2 <= right1) {

                // Odd total elements
                if ((m + n) % 2 == 1) {
                    return Math.max(left1, left2);
                }

                // Even total elements
                return (Math.max(left1, left2)
                      + Math.min(right1, right2)) / 2.0;
            }

            // Move towards left
            else if (left1 > right2) {
                high = i - 1;
            }

            // Move towards right
            else {
                low = i + 1;
            }
        }

        return 0.0;
    }

    public static void main(String[] args) {

        MedianOfTwoSortedArrays obj =
                new MedianOfTwoSortedArrays();

        int[] nums1 = {1, 3};
        int[] nums2 = {2};

        System.out.println(
                obj.findMedianSortedArrays(nums1, nums2)
        );

        int[] nums3 = {1, 2};
        int[] nums4 = {3, 4};

        System.out.println(
                obj.findMedianSortedArrays(nums3, nums4)
        );
    }
}
