import java.util.Arrays;

public class KthSmallestProduct {
    public static long kthSmallestProduct(int[] nums, long k) {
        Arrays.sort(nums);
        int n = nums.length;

        long left = (long) -1e10, right = (long) 1e10;
        long ans = 0;

        while (left <= right) {
            long mid = left + (right - left) / 2;
            long count = countSmallerOrEqual(nums, mid);

            if (count >= k) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    private static long countSmallerOrEqual(int[] nums, long x) {
        int n = nums.length;
        long count = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] < 0) {
                int l = i + 1, r = n - 1, pos = n;
                while (l <= r) {
                    int m = (l + r) / 2;
                    if ((long) nums[i] * nums[m] <= x) {
                        r = m - 1;
                    } else {
                        l = m + 1;
                    }
                }
                count += n - l;
            } else if (nums[i] == 0) {
                if (x >= 0) count += n - i - 1;
            } else {
                int l = i + 1, r = n - 1, pos = i;
                while (l <= r) {
                    int m = (l + r) / 2;
                    if ((long) nums[i] * nums[m] <= x) {
                        l = m + 1;
                    } else {
                        r = m - 1;
                    }
                }
                count += l - i - 1;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {-4, -2, 0, 3, 5};
        int k = 8;
        System.out.println(kthSmallestProduct(nums, k)); // Output: 0
    }
}
