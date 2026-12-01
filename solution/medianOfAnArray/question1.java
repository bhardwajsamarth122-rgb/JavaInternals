package solution.medianOfAnArray;

import java.util.List;
import java.util.TreeMap;

public class question1 {
    public static void main(String[] args) {
        int[] nums = {5, -2, 1, 3, 7, 3, 6, 4, -1};
        Solution sol = new Solution();
        double[] median = sol.func(nums, 5);

        for(double val : median) {
            System.out.print(val + " ");
        }
    }
}


class Solution {

    int leftSize;
    int rightSize;

    public void fill(int val, int del, int size,
                     TreeMap<Integer, Integer> left,
                     TreeMap<Integer, Integer> right) {

        int half = (size + 1) / 2;

        // DELETE
        if (del != Integer.MAX_VALUE) {

            if (right.containsKey(del)) {
                right.put(del, right.get(del) - 1);
                rightSize--;

                if (right.get(del) == 0) {
                    right.remove(del);
                }
            } else {
                left.put(del, left.get(del) - 1);
                leftSize--;

                if (left.get(del) == 0) {
                    left.remove(del);
                }
            }

            // Rebalance
            if (leftSize < half) {
                int first = right.firstKey();

                right.put(first, right.get(first) - 1);
                if (right.get(first) == 0) {
                    right.remove(first);
                }

                rightSize--;

                left.put(first, left.getOrDefault(first, 0) + 1);
                leftSize++;
            }

            return;
        }

        // INSERT
        if (leftSize < half) {
            left.put(val, left.getOrDefault(val, 0) + 1);
            leftSize++;
            return;
        }

        int last = left.lastKey();

        if (val < last) {

            left.put(last, left.get(last) - 1);

            if (left.get(last) == 0) {
                left.remove(last);
            }

            left.put(val, left.getOrDefault(val, 0) + 1);

            right.put(last, right.getOrDefault(last, 0) + 1);

            rightSize++;
            return;
        }

        right.put(val, right.getOrDefault(val, 0) + 1);
        rightSize++;
    }

    public double[] func(int[] nums, int k) {

        TreeMap<Integer, Integer> left = new TreeMap<>();
        TreeMap<Integer, Integer> right = new TreeMap<>();

        leftSize = 0;
        rightSize = 0;

        int n = nums.length;

        double[] answer = new double[n - k + 1];

        for (int i = 0; i < k; i++) {
            fill(nums[i], Integer.MAX_VALUE, k, left, right);
        }

        answer[0] = median(left, right, k);

        for (int i = k; i < n; i++) {

            fill(0, nums[i - k], k, left, right);

            fill(nums[i], Integer.MAX_VALUE, k, left, right);

            answer[i - k + 1] = median(left, right, k);
        }

        return answer;
    }

    public double median(TreeMap<Integer, Integer> left,
                         TreeMap<Integer, Integer> right, int k) {

        if (k % 2 == 1) {
            return left.lastKey();
        }

        return ((double) left.lastKey() + right.firstKey()) / 2.0;
    }
}