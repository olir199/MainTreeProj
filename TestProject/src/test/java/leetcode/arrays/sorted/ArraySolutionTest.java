package leetcode.arrays.sorted;

import org.junit.Test;

import static org.junit.Assert.*;

public class ArraySolutionTest {
    @Test
    public void test_1(){
        Solution s = new Solution();
        int arr1[] = {1,2,3,0,0,0};
        int arr2[] = {2,5,6};
        s.merge(arr1,3,arr2,3);
    }

    @Test
    public void test_2(){
        Solution s = new Solution();
        int arr1[] = {1};
        int arr2[] = {};
        s.merge(arr1,1,arr2,0);
    }

    @Test
    public void test_3(){
        Solution s = new Solution();
        int arr1[] = {1,0};
        int arr2[] = {2};
        s.merge(arr1,1,arr2,1);
    }


    @Test
    public void test_4(){
        Solution s = new Solution();
        int arr1[] = {2,0};
        int arr2[] = {1};
        s.merge(arr1,1,arr2,1);
    }

}

