package leetcode.Logical;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int firstNumber = nums[i];
            int secondNumber = target - firstNumber;
            if (map.containsKey(secondNumber)) {
                return new int[]{map.get(secondNumber), i};
            }
            map.put(firstNumber, i);
        }
        return new int[]{};
    }
}