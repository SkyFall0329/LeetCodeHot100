import java.util.*;

public class TwoSum_1 {
        public int[] twoSum(int[] nums, int target) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                int complement = target - nums[i];
                if (map.containsKey(complement)) {
                    return new int[]{map.get(complement), i};
                }
                map.put(nums[i], i);
            }
            return new int[]{-1, -1};
        }

        public static void main(String[] args) {
            TwoSum_1 twoSum = new TwoSum_1();
            int[] res = twoSum.twoSum(new int[]{3, 2, 4}, 6);
            System.out.println(Arrays.toString(res)); // ✅ 输出: [1, 2]
        }
}
