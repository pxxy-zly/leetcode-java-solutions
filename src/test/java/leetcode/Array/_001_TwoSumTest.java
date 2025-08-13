package leetcode.Array;

import static org.junit.Assert.assertArrayEquals;
import org.junit.Test;

public class _001_TwoSumTest {

    private _001_TwoSum twoSum = new _001_TwoSum();

    @Test
    public void testNormalCase() {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] expected = {0, 1};
        int[] result = twoSum.twoSum(nums, target);
        assertArrayEquals(expected, result);
    }

    @Test
    public void testDifferentPositions() {
        int[] nums = {3, 2, 4};
        int target = 6;
        int[] expected = {1, 2};
        int[] result = twoSum.twoSum(nums, target);
        assertArrayEquals(expected, result);
    }

    @Test
    public void testSameElements() {
        int[] nums = {3, 3};
        int target = 6;
        int[] expected = {0, 1};
        int[] result = twoSum.twoSum(nums, target);
        assertArrayEquals(expected, result);
    }

    @Test
    public void testMultipleSolutions() {
        int[] nums = {1, 2, 3, 4};
        int target = 5;
        int[] result = twoSum.twoSum(nums, target);
        // 验证结果是有效的索引对
        assert result.length == 2;
        assert nums[result[0]] + nums[result[1]] == target;
    }
}

