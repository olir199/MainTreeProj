package leetcode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    public int[] twoSumBrutForce(int[] nums, int target) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 1; j < nums.length; j++) {
                if (target - nums[i] == nums[j]) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    public int[] twoSum(int[] nums, int target) {
        Map<Object, Integer> solutionMap = new HashMap();
        for (int i = 0; i < nums.length; i++) {
            solutionMap.put(nums[i], i);
        }
        for (int i = 0; i < nums.length; i++) {

            final Integer secondNumberForSum = solutionMap.get(target - nums[i]);
            if (secondNumberForSum != null && secondNumberForSum != i) {
                return new int[]{i, secondNumberForSum};
            }
        }

        return new int[]{-1, -1};
    }

    public int[] twoSumBest(int[] nums, int target) {
        Map<Integer, Integer> solutionMap = new HashMap();
        for (int i = 0; i < nums.length; i++) {
            int x = target - nums[i];
            if (solutionMap.containsKey(x)) {
                return new int[]{solutionMap.get(x), i};
            } else {
                solutionMap.put(nums[i], i);
            }
        }
        return null;
    }


    private int convertLinkedListToNumber(ListNode listNode, int decimal) {
        if (listNode == null) {
            return 0;
        }
        return listNode.val * decimal + convertLinkedListToNumber(listNode.next, decimal * 10);
    }

    private ListNode convertIntToListNodeRecursive(int num) {
        if (num == 0) {
            return null;
        }
        ListNode node = new ListNode(num % 10);
        node.next = convertIntToListNodeRecursive(num / 10);
        return node;
    }

    public ListNode addTwoNumberWithRecursiveMethods(ListNode l1, ListNode l2) {
        int num1 = convertLinkedListToNumber(l1, 1);
        int num2 = convertLinkedListToNumber(l2, 1);
        return convertIntToListNodeRecursive(num1 + num2);
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int num = 0;
        int decimal = 1;
        int num2 = 0;

        while (l1 != null) {
            num += l1.val * decimal;
            decimal *= 10;
            l1 = l1.next;
        }

        decimal = 1;
        while (l2 != null) {
            num2 += l2.val * decimal;
            decimal *= 10;
            l2 = l2.next;
        }

        int sum = num2 + num;

        ListNode head = null;
        ListNode current = null;

        if (sum == 0) {
            return new ListNode(0);
        }
        while (sum > 0) {
            if (head == null) {
                head = new ListNode(sum % 10);
                current = head;
            } else {
                current.next = new ListNode(sum % 10);
                current = current.next;
            }

            sum = sum / 10;
        }
        return head;
    }

    public ListNode addTwoNumbersByUsingListNode(ListNode l1, ListNode l2) {
        ListNode head = new ListNode(0);
        ListNode dynamicPointer = head;
        int firstNum, secondNum;
        while (l1 != null || l2 != null) {
            firstNum = 0;
            secondNum = 0;
            if (l1 != null) {
                firstNum = l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                secondNum = l2.val;
                l2 = l2.next;
            }
            int sum = firstNum + secondNum;

            dynamicPointer.val += sum % 10;
            if (dynamicPointer.val > 9) {
                dynamicPointer.val = dynamicPointer.val % 10;
                sum += 1;
            }


            if (l1 != null || l2 != null || sum / 10 > 0) {
                dynamicPointer.next = new ListNode(0);
                dynamicPointer = dynamicPointer.next;
                if (sum / 10 > 0) {
                    dynamicPointer.val = sum / 10;
                }
            }

        }
        return head;
    }

    public int lengthOfLongestSubstring(String s) {
        Set<Character> mainSet = new HashSet<>();
        Set<Character> tempSet = new HashSet<>();
        int j = 0;
        for (int i = 0; i < s.length(); i++) {
            if (!tempSet.contains(s.charAt(i))) {
                tempSet.add(s.charAt(i));
            } else {

                if (tempSet.size() > mainSet.size()) {
                    mainSet.clear();
                    mainSet.addAll(tempSet);

                }
                i = ++j - 1;
                tempSet.clear();
            }
        }
        return (tempSet.size() > mainSet.size() ? tempSet.size() : mainSet.size());
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int index1 = 0;
        int index2 = 0;
        int index3 = 0;
        int[] nums3 = new int[nums1.length + nums2.length];
        for (; index3 < nums1.length + nums2.length; index3++) {
            if (index1 < nums1.length && index2 < nums2.length) {
                if (nums1[index1] < nums2[index2]) {
                    nums3[index3] = nums1[index1++];
                } else {
                    nums3[index3] = nums2[index2++];
                }
            } else if (index1 < nums1.length && index2 == nums2.length) {
                nums3[index3] = nums1[index1++];
            } else if (index2 < nums2.length && index1 == nums1.length) {
                nums3[index3] = nums2[index2++];
            } else {
                break;
            }

        }
        if (index3 % 2 == 0) {
            return (nums3[index3 / 2 - 1] + nums3[index3 / 2]) / 2.0;
        } else {
            return nums3[index3 / 2];
        }
    }

    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }

        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            // Check for odd-length palindromes (center is a single character)
            int len1 = expandAroundCenter(s, i, i);
            // Check for even-length palindromes (center is between two characters)
            int len2 = expandAroundCenter(s, i, i + 1);
            int len = Math.max(len1, len2);

            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }

        return s.substring(start, end + 1);
    }

    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    public String convert(String s, int numRows) {
        if (numRows == 1) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean goingDown = false;

        for (char c : s.toCharArray()) {
            rows[currentRow].append(c);

            if (currentRow == 0 || currentRow == numRows - 1) {
                goingDown = !goingDown;
            }

            currentRow += goingDown ? 1 : -1;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }

    public int reverse(int x) {
        if (x == 0  || x == Integer.MIN_VALUE) {
            return 0;
        }
        int y = Math.abs(x);
        StringBuilder s = new StringBuilder();
        while (y != 0 ) {
            s.append(y%10);
            y = y / 10;
        }
        if (Integer.MAX_VALUE < Long.valueOf(s.toString())){
            return 0;
        }
        if (x > 0 ) {
            return Integer.valueOf(s.toString());
        }
        else {
            return -1*Integer.valueOf(s.toString());
        }
    }
}