package leetcode;

import org.junit.Test;

public class SolutionTest2 {
    @Test
    public void testLengthOfLongestSubstring() {
        Solution solution = new Solution();
        assert(2==solution.lengthOfLongestSubstring("aab"));
    }
    @Test
    public void testLengthOfLongestSubstring2() {
        Solution solution = new Solution();
        assert(3==solution.lengthOfLongestSubstring("bwf"));
    }
    @Test
    public void testLengthOfLongestSubstring3() {
        Solution solution = new Solution();
        assert(1==solution.lengthOfLongestSubstring(" "));
    }
    @Test
    public void testLengthOfLongestSubstring4() {
        Solution solution = new Solution();
        assert(3==solution.lengthOfLongestSubstring("abcabcbb"));
    }
    @Test
    public void testLengthOfLongestSubstring5() {
        Solution solution = new Solution();
        assert(3==solution.lengthOfLongestSubstring("dvdf"));
    }

    @Test
    public void testLengthOfLongestSubstring6() {
        Solution solution = new Solution();
        assert(4==solution.lengthOfLongestSubstring("jbpnbwwd"));
    }





}
