package leetcode.sum3;



import leetcode.arrays.sorted.Solution;
import org.junit.Test;

import static org.junit.Assert.*;

public class sum3SolutionTest {
    @Test
    public void testThreeSumExample1() {
        Sum3Solution solution = new Sum3Solution();
        int[] nums = {-1, 0, 1, 2, -1, -4};
        java.util.List<java.util.List<Integer>> result = solution.threeSum(nums);
        java.util.List<java.util.List<Integer>> expected = java.util.Arrays.asList(
                java.util.Arrays.asList(-1, -1, 2),
                java.util.Arrays.asList(-1, 0, 1)
        );
        assertEquals(expected.size(), result.size());
        assertTrue(result.containsAll(expected));
    }

    @Test
    public void testThreeSumExample2() {
        Sum3Solution solution = new Sum3Solution();
        int[] nums = {0, 1, 1};
        java.util.List<java.util.List<Integer>> result = solution.threeSum(nums);
        assertEquals(0, result.size());
    }

    @Test
    public void testThreeSumExample3() {
        Sum3Solution solution = new Sum3Solution();
        int[] nums = {0, 0, 0};
        java.util.List<java.util.List<Integer>> result = solution.threeSum(nums);
        java.util.List<java.util.List<Integer>> expected = java.util.Arrays.asList(
                java.util.Arrays.asList(0, 0, 0)
        );
        assertEquals(expected, result);
    }

}