package leetcode.arrays.sorted;

import leetcode.sum3.Sum3Solution;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class  Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        List<Integer> tmp = Arrays.stream(nums1).boxed().collect(Collectors.toList());


        for (int i = 0, j = 0, z = 0; i < m || j < n; z++) {
            if (  i < m && m > 0 && ( n == 0 || j==n || tmp.get(i) < nums2[j])) {
                nums1[z] = tmp.get(i++);
            } else {
                nums1[z] = nums2[j++];
            }
        }

        for (int i = 0; i < nums1.length; i++) {
            System.out.println(nums1[i]);
        }
    }
}
