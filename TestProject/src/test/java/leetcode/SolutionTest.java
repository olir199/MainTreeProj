package leetcode;


import org.junit.Test;

import java.util.List;

public class SolutionTest {
    @Test
    public void test1()
    {
        Solution solution = new Solution();
        int[] nums = {3,2,4};
        int target = 6;
        int[] result = solution.twoSumBest(nums, target);
        assert result[0] == 1 && result[1] == 2;
    }
    @Test
    public void test2()
    {
        Solution solution = new Solution();
        int[] nums = {2,7,11,15};
        int target = 9;
        int[] result = solution.twoSumBest(nums, target);
        assert result[0] == 0 && result[1] == 1;
    }
    @Test
    public void test3()
    {
        Solution solution = new Solution();
        int[] nums = {3,6,9,1,8,3};
        int target = 6;
        int[] result = solution.twoSumBest(nums, target);
        assert result[0] == 0 && result[1] == 5;
    }

    @Test
    public void testAddTwoNumbers() {
        Solution solution = new Solution();
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4) ;
        l1.next.next = new ListNode(3);

        ListNode l23 = new ListNode(4);
        ListNode l22 = new ListNode(6,l23);
        ListNode l2 = new ListNode(5,l22);

        ListNode l3 = new ListNode(7,new ListNode(0,new ListNode(8)));
        //assert(solution.addTwoNumbers(l1,l2)).equals(l3);
        //assert(solution.addTwoNumberWithRecursiveMethods(l1,l2).equals(l3));
        assert(solution.addTwoNumbersByUsingListNode(l1,l2).equals(l3));

    }
    @Test
    public void zeroLinkedListTest(){
        Solution solution = new Solution();
        ListNode l1 = new ListNode(0);
        ListNode l2 = new ListNode(0);
        ListNode l3 = new ListNode(0);
        assert(solution.addTwoNumbersByUsingListNode(l1,l2).equals(l3));
    }
    @Test
    public void testNumberwithZeroes(){
        Solution solution = new Solution();

        ListNode l1 = new ListNode(9,new ListNode(9,new ListNode(9,new ListNode
                (9,new ListNode(9,
                new ListNode(9,new ListNode(9)))))));
        ListNode l2 = new ListNode(9,new ListNode(9,new ListNode(9,new ListNode(9))));

        ListNode l3 = new ListNode(8,new ListNode(9,new ListNode(9,new ListNode(9,new ListNode(0,new ListNode(0,
                new ListNode(0,new ListNode(1))))))));
        assert(solution.addTwoNumbersByUsingListNode(l1,l2).equals(l3));
    }





}