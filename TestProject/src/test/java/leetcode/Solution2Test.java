package leetcode;

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.*;

public class Solution2Test {
    @Test
    public void test42(){
        Solution2 s2 = new Solution2();
        int res = s2.myAtoi("42");
        assertTrue( 42 == res );
    }
    @Test
    public void testMinus42WithLeadingSpace(){
        Solution2 s2 = new Solution2();
        int res = s2.myAtoi(" -042");
        assertTrue( -42 == res );
    }
    @Test
    public void test1337(){
        Solution2 s2 = new Solution2();
        int res = s2.myAtoi("1337c0d3");
        assertTrue( 1337 == res );
    }
    @Test
    public void test0Minus1(){
        Solution2 s2 = new Solution2();
        int res = s2.myAtoi("0-1");
        assertTrue( 0 == res );
    }
    @Test
    public void testMinusHuge(){
        Solution2 s2 = new Solution2();
        int res = s2.myAtoi("-2147483647");
        assertTrue( -2147483647 == res );
        int res2 = s2.myAtoi("-91283472332");
        assertTrue( -2147483648 == res2 );


    }
    @Test
    public void test91283472332(){
        Solution2 s2 = new Solution2();
        int res = s2.myAtoi("91283472332");
        assertTrue( 2147483647 == res );
    }
    @Test
    public void testPlus1(){
        Solution2 s2 = new Solution2();
        int res = s2.myAtoi("+1");
        assertTrue( 1 == res );
    }





}