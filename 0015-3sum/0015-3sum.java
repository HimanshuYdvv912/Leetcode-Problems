import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> set = new HashSet<>();
        Arrays.sort(nums);   
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            HashSet<Integer> sum = new HashSet<>();
            for (int j = i + 1; j < n; j++) {
                int third = -(nums[i] + nums[j]);

                if (sum.contains(third)) {
                    set.add(Arrays.asList(nums[i], third, nums[j]));
                }

                sum.add(nums[j]);
            }
        }

        return new ArrayList<>(set);
    }
}