package leetcode;

import org.junit.Test;

public class SolutionTest3 {
    @Test
    public void medianTest() {
        Solution s = new Solution();
        int[] arr1 = {1,2};
        int[] arr2 = {3,4};
        assert(2.5 == s.findMedianSortedArrays(arr1,arr2));
    }
    @Test
    public void medianZeroTest() {
        Solution s = new Solution();
        int[] arr1 = {0,0};
        int[] arr2 = {0,0};
        assert(0 == s.findMedianSortedArrays(arr1,arr2));
    }
    @Test
    public void testLongestPalindrom99() {
        Solution s = new Solution();
        assert("99".equals(s.longestPalindrome("123456799")));
    }
    @Test
    public void testLongestPalindromRacecar() {
        Solution s = new Solution();
        assert("racecar".equals(s.longestPalindrome("dfdracecaraba")));
    }
    @Test
    public void testLongestPalindromA() {
        Solution s = new Solution();
        assert("a".equals(s.longestPalindrome("a")));
    }
    @Test
    public void testReverse() {
        Solution s = new Solution();
        assert(123 == s.reverse(321));
    }
    @Test
    public void testReverseNegative() {
        Solution s = new Solution();
        assert(-123 == s.reverse(-321));
    }
    @Test
    public void testReverse0() {
        Solution s = new Solution();
        assert(0 == s.reverse(0));
    }

    @Test
    public void testReverseSomeBigNumber() {
        Solution s = new Solution();
        assert(0 == s.reverse(1534236469));
    }
    @Test
    public void tesMinInt() {
        Solution s = new Solution();
        assert(0 == s.reverse(-2147483648));
    }
}
